package agh.po.symulatorgui;

import agh.po.symulator.Samochod;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import agh.po.symulator.Pozycja;
import agh.po.symulator.Silnik;
import agh.po.symulator.SkrzyniaBiegow;
import agh.po.symulator.Sprzeglo;
import agh.po.symulator.Komponent;
import javafx.scene.control.Alert;
import agh.po.symulator.SamochodListener;

public class SamochodController implements SamochodListener {

    // ---------- Samochod ----------
    @FXML
    private TextField modelTextField;
    @FXML
    private TextField registrationTextField;
    @FXML
    private TextField carWeightTextField;
    @FXML
    private TextField speedTextField;
    @FXML
    private Button startButton;
    @FXML
    private Button stopButton;

    // ---------- Skrzynia biegow ----------
    @FXML
    private TextField gearboxNameTextField;
    @FXML
    private TextField gearboxPriceTextField;
    @FXML
    private TextField gearboxWeightTextField;
    @FXML
    private TextField gearTextField;
    @FXML
    private Button gearUpButton;
    @FXML
    private Button gearDownButton;

    // ---------- Silnik ----------
    @FXML
    private TextField engineNameTextField;
    @FXML
    private TextField enginePriceTextField;
    @FXML
    private TextField engineWeightTextField;
    @FXML
    private TextField rpmTextField;
    @FXML
    private Button throttleUpButton;
    @FXML
    private Button throttleDownButton;

    // ---------- Sprzeglo ----------
    @FXML
    private TextField clutchNameTextField;
    @FXML
    private TextField clutchPriceTextField;
    @FXML
    private TextField clutchWeightTextField;
    @FXML
    private TextField clutchStateTextField;
    @FXML
    private Button clutchPressButton;
    @FXML
    private Button clutchReleaseButton;

    // ---------- Gorny pasek i mapa ----------
    @FXML
    private ComboBox<Samochod> carComboBox;
    @FXML
    private Button addCarButton;
    @FXML
    private Button removeCarButton;
    @FXML
    private Pane mapPane;
    @FXML
    private VBox carBox;
    @FXML
    private ImageView carImageView;
    @FXML
    private Label carLabel;
    // ---------- Model ----------
    private ObservableList<Samochod> samochody = FXCollections.observableArrayList();
    private Samochod samochod; // aktualnie wybrany samochod

    @FXML
    public void initialize() {
        // ikona jest juz wczytana w FXML (<Image url="@/images/car.png"/>), wiec jej nie ladujemy
        samochody.add(stworzSamochod("Fiat 126p", "KR 12345", 600, 0, 0));
        samochody.add(stworzSamochod("Audi A4", "KR 67890", 1450, 200, 120));
        samochody.add(stworzSamochod("BMW M3", "WA 55555", 1600, 400, 250));

        carComboBox.setItems(samochody);
        carComboBox.setOnAction(event ->
                ustawAktywny(carComboBox.getSelectionModel().getSelectedItem()));

        // selectFirst() z kodu nie uruchamia setOnAction, wiec ustawAktywny wolamy sami
        carComboBox.getSelectionModel().selectFirst();
        ustawAktywny(carComboBox.getSelectionModel().getSelectedItem());

        // klikniecie na mapie = nowy cel jazdy (wspolrzedne sa wzgledem mapPane)
        mapPane.setOnMouseClicked(event -> {
            if (samochod == null) {
                return; // wszystkie samochody usuniete - nie ma czym jechac
            }
            // pozycja z modelu przesuwa carBox, ktory w FXML stoi juz na layoutX/layoutY,
            // wiec odejmujemy to przesuniecie i pol ikony - wtedy srodek ikony trafia w klikniety punkt
            double x = event.getX() - carBox.getLayoutX() - carBox.getWidth() / 2;
            double y = event.getY() - carBox.getLayoutY() - carBox.getHeight() / 2;

            // cel ograniczamy tak, zeby cala ikona zostala na mapie (przy brzegu nie wjedzie na panele obok)
            double minX = -carBox.getLayoutX();
            double minY = -carBox.getLayoutY();
            double maxX = mapPane.getWidth() - carBox.getLayoutX() - carBox.getWidth();
            double maxY = mapPane.getHeight() - carBox.getLayoutY() - carBox.getHeight();
            x = Math.max(minX, Math.min(x, maxX));
            y = Math.max(minY, Math.min(y, maxY));

            samochod.jedzDo(new Pozycja(x, y));
        });
    }

    // samochod powiadamia nas o zmianie stanu - takze z WLASNEGO watku,
    // a kontrolki JavaFX wolno zmieniac tylko w watku JavaFX -> runLater
    @Override
    public void update() {
        Platform.runLater(() -> refresh());
    }

    // wypisujemy sie ze starego samochodu i zapisujemy do nowego
    private void ustawAktywny(Samochod nowy) {
        if (samochod != null) samochod.removeListener(this);
        samochod = nowy;
        if (samochod != null) samochod.addListener(this);
        refresh();
    }

    // tworzy samochod z kompletem czesci; x, y - pozycja startowa na mapie
    private Samochod stworzSamochod(String model, String nrRejestracyjny, double waga, double x, double y) {
        Sprzeglo sprzeglo = new Sprzeglo("Sachs", "S1");
        sprzeglo.setCena(800);
        sprzeglo.setWaga(8);

        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("ZF", "6HP", 6, sprzeglo);
        skrzynia.setCena(4500);
        skrzynia.setWaga(70);

        Silnik silnik = new Silnik("Bosch", "M1", 6000);
        silnik.setCena(12000);
        silnik.setWaga(150);

        return new Samochod(model, nrRejestracyjny, waga, silnik, skrzynia, new Pozycja(x, y));
    }

    // =================== AKCJE ===================

    @FXML
    private void onStartButton() {
        samochod.wlacz();

    }

    @FXML
    private void onStopButton() {
        samochod.wylacz();

    }

    @FXML
    private void onGearUpButton() {
        try {
            samochod.zwiekszBieg();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }

    }

    @FXML
    private void onGearDownButton() {
        try {
            samochod.zmniejszBieg();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }

    }

    @FXML
    private void onThrottleUpButton() {
        try {
            samochod.zwiekszObroty();
        } catch (IllegalStateException e) { // silnik wylaczony
            pokazBlad(e.getMessage());
        }

    }

    @FXML
    private void onThrottleDownButton() {
        try {
            samochod.zmniejszObroty();
        } catch (IllegalStateException e) { // silnik wylaczony
            pokazBlad(e.getMessage());
        }

    }

    @FXML
    private void onClutchPressButton() {
        samochod.wcisnijSprzeglo();

    }

    @FXML
    private void onClutchReleaseButton() {
        samochod.zwolnijSprzeglo();

    }

    // =================== DODAWANIE SAMOCHODU ===================

    @FXML
    private void onAddCarButton() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("dodaj-samochod-view.fxml"));
        Stage stage = new Stage();
        stage.setScene(new Scene(loader.load()));
        stage.setTitle("Dodaj nowy samochód");
        DodajSamochodController ctrl = loader.getController();
        ctrl.setMainController(this);
        stage.show();
    }

    // wolane z okna dodawania po poprawnej walidacji
    public void dodajSamochod(Samochod nowy) {
        samochody.add(nowy);
        carComboBox.getSelectionModel().select(nowy);
        ustawAktywny(nowy); // select() z kodu nie uruchamia setOnAction
    }

    // =================== USUWANIE SAMOCHODU ===================

    @FXML
    private void onRemoveCarButton() {
        if (samochod == null) {
            return; // lista jest juz pusta
        }
        Samochod usuwany = samochod;
        ustawAktywny(null);         // wypisujemy sie z usuwanego samochodu
        samochody.remove(usuwany);
        usuwany.interrupt();        // konczymy jego watek: sleep() rzuci InterruptedException, a run() zrobi return

        if (!samochody.isEmpty()) {
            // select z kodu nie uruchamia setOnAction, wiec ustawAktywny wolamy sami
            carComboBox.getSelectionModel().selectFirst();
            ustawAktywny(carComboBox.getSelectionModel().getSelectedItem());
        } else {
            carComboBox.getSelectionModel().clearSelection();
        }
    }

    public boolean czyNumerZajety(String nrRejestracyjny) {
        for (Samochod s : samochody) {
            if (s.getNrRejestracyjny().equalsIgnoreCase(nrRejestracyjny)) {
                return true;
            }
        }
        return false;
    }

    // =================== WIDOK ===================

    private void refresh() {
        // po usunieciu ostatniego samochodu nie ma czego pokazywac
        boolean jestSamochod = samochod != null;
        ustawPrzyciskiAkcji(jestSamochod);
        carBox.setVisible(jestSamochod);
        if (!jestSamochod) {
            wyczyscPola();
            return;
        }

        // samochod
        modelTextField.setText(samochod.getModel());
        registrationTextField.setText(samochod.getNrRejestracyjny());
        carWeightTextField.setText(String.format("%.0f kg", samochod.getWaga()));
        speedTextField.setText(String.format("%.1f km/h", samochod.getPredkosc())
                + (samochod.isWlaczony() ? "" : " (wyłączony)"));

        // wspolne pola z Komponent - jedna metoda dla trzech czesci
        SkrzyniaBiegow skrzynia = samochod.getSkrzynia();
        Silnik silnik = samochod.getSilnik();
        Sprzeglo sprzeglo = skrzynia.getSprzeglo();
        pokazKomponent(skrzynia, gearboxNameTextField, gearboxPriceTextField, gearboxWeightTextField);
        pokazKomponent(silnik, engineNameTextField, enginePriceTextField, engineWeightTextField);
        pokazKomponent(sprzeglo, clutchNameTextField, clutchPriceTextField, clutchWeightTextField);

        // pola specyficzne
        gearTextField.setText(skrzynia.getAktualnyBieg() == 0 ? "luz" : String.valueOf(skrzynia.getAktualnyBieg()));
        rpmTextField.setText(String.valueOf(silnik.getObroty()));
        clutchStateTextField.setText(sprzeglo.getStanSprzegla() ? "wciśnięte" : "zwolnione");

        // ikona podaza za pozycja z modelu (przesuwamy cale pudelko: obrazek + podpis)
        carLabel.setText(samochod.getModel());
        carBox.setTranslateX(samochod.getPozycja().getX());
        carBox.setTranslateY(samochod.getPozycja().getY());
    }

    // bez wybranego samochodu przyciski akcji sa wylaczone - nie da sie kliknac i dostac NullPointerException
    private void ustawPrzyciskiAkcji(boolean aktywne) {
        Button[] przyciski = {startButton, stopButton, gearUpButton, gearDownButton,
                throttleUpButton, throttleDownButton, clutchPressButton, clutchReleaseButton, removeCarButton};
        for (Button b : przyciski) {
            b.setDisable(!aktywne);
        }
    }

    private void wyczyscPola() {
        TextField[] pola = {modelTextField, registrationTextField, carWeightTextField, speedTextField,
                gearboxNameTextField, gearboxPriceTextField, gearboxWeightTextField, gearTextField,
                engineNameTextField, enginePriceTextField, engineWeightTextField, rpmTextField,
                clutchNameTextField, clutchPriceTextField, clutchWeightTextField, clutchStateTextField};
        for (TextField pole : pola) {
            pole.clear();
        }
    }

    private void pokazKomponent(Komponent k, TextField nazwa, TextField cena, TextField waga) {
        nazwa.setText(k.getNazwa());
        cena.setText(String.format("%.0f zł", k.getCena()));
        waga.setText(String.format("%.0f kg", k.getWaga()));
    }
    private void pokazBlad(String wiadomosc) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Błąd");
        alert.setHeaderText(null);
        alert.setContentText(wiadomosc);
        alert.showAndWait();
    }
}