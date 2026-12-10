package agh.po.symulatorgui;

import agh.po.symulator.Samochod;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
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

public class SamochodController {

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
        carComboBox.setOnAction(event -> {
            samochod = carComboBox.getSelectionModel().getSelectedItem();
            refresh();
        });

        // selectFirst() z kodu nie uruchamia setOnAction, wiec ustawiamy samochod i odswiezamy sami
        carComboBox.getSelectionModel().selectFirst();
        samochod = carComboBox.getSelectionModel().getSelectedItem();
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
        refresh();
    }

    @FXML
    private void onStopButton() {
        samochod.wylacz();
        refresh();
    }

    @FXML
    private void onGearUpButton() {
        try {
            samochod.getSkrzynia().zwiekszBieg();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }
        refresh();
    }

    @FXML
    private void onGearDownButton() {
        try {
            samochod.getSkrzynia().zmniejszBieg();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }
        refresh();
    }

    @FXML
    private void onThrottleUpButton() {
        try {
            samochod.getSilnik().zwiekszObroty();
        } catch (IllegalStateException e) { // silnik wylaczony
            pokazBlad(e.getMessage());
        }
        refresh();
    }

    @FXML
    private void onThrottleDownButton() {
        try {
            samochod.getSilnik().zmniejszObroty();
        } catch (IllegalStateException e) { // silnik wylaczony
            pokazBlad(e.getMessage());
        }
        refresh();
    }

    @FXML
    private void onClutchPressButton() {
        samochod.getSkrzynia().getSprzeglo().wcisnij();
        refresh();
    }

    @FXML
    private void onClutchReleaseButton() {
        samochod.getSkrzynia().getSprzeglo().zwolnij();
        refresh();
    }

    // =================== WIDOK ===================

    private void refresh() {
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