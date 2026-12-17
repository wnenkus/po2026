package agh.po.symulatorgui;

import agh.po.symulator.Pozycja;
import agh.po.symulator.RodzajSilnika;
import agh.po.symulator.Samochod;
import agh.po.symulator.Silnik;
import agh.po.symulator.SkrzyniaBiegow;
import agh.po.symulator.Sprzeglo;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class DodajSamochodController {

    @FXML
    private TextField modelTextField;
    @FXML
    private TextField registrationTextField;
    @FXML
    private TextField weightTextField;
    @FXML
    private ComboBox<RodzajSilnika> engineComboBox;
    @FXML
    private ComboBox<Integer> gearsComboBox;
    @FXML
    private Button confirmButton;
    @FXML
    private Button cancelButton;

    private SamochodController mainController; // glowne okno - do niego oddajemy nowy samochod

    public void setMainController(SamochodController mainController) {
        this.mainController = mainController;
    }

    @FXML
    public void initialize() {
        engineComboBox.getItems().addAll(RodzajSilnika.values());
        engineComboBox.getSelectionModel().selectFirst();

        gearsComboBox.getItems().addAll(5, 6);
        gearsComboBox.getSelectionModel().selectFirst();
    }

    @FXML
    private void onConfirmButton() {
        // 1. walidacja
        String model = modelTextField.getText().trim();
        if (model.isEmpty()) {
            pokazBlad("Podaj model");
            return;
        }

        String nrRejestracyjny = registrationTextField.getText().trim().toUpperCase();
        if (nrRejestracyjny.isEmpty()) {
            pokazBlad("Podaj numer rejestracyjny");
            return;
        }
        if (mainController.czyNumerZajety(nrRejestracyjny)) {
            pokazBlad("Samochod o numerze " + nrRejestracyjny + " juz jest na liscie");
            return;
        }

        double waga;
        try {
            waga = Double.parseDouble(weightTextField.getText().trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            pokazBlad("Waga musi byc liczba, np. 1200");
            return;
        }
        if (waga <= 0) {
            pokazBlad("Waga musi byc wieksza od zera");
            return;
        }

        // 2. budujemy samochod - kazdy dostaje nowe czesci
        Silnik silnik = engineComboBox.getValue().utworz();

        Sprzeglo sprzeglo = new Sprzeglo("Sachs", "S1");
        sprzeglo.setCena(800);
        sprzeglo.setWaga(8);

        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("ZF", gearsComboBox.getValue() + "-biegowa",
                gearsComboBox.getValue(), sprzeglo);
        skrzynia.setCena(4500);
        skrzynia.setWaga(70);

        Samochod nowy = new Samochod(model, nrRejestracyjny, waga, silnik, skrzynia, new Pozycja(0, 0));

        // 3. oddajemy glownemu oknu i zamykamy formularz
        mainController.dodajSamochod(nowy);
        zamknij();
    }

    @FXML
    private void onCancelButton() {
        zamknij();
    }

    private void zamknij() {
        ((Stage) confirmButton.getScene().getWindow()).close();
    }

    private void pokazBlad(String wiadomosc) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Błędne dane");
        alert.setHeaderText(null);
        alert.setContentText(wiadomosc);
        alert.showAndWait();
    }
}
