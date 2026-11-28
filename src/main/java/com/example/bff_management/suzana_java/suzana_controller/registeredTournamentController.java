package com.example.bff_management.suzana_java.suzana_controller;

import com.example.bff_management.suzana_java.suzana_model_class.RegisteredTournament;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.*;
import java.util.ArrayList;

public class registeredTournamentController
{
    @javafx.fxml.FXML
    private TableColumn <RegisteredTournament,String>teamTC;
    @javafx.fxml.FXML
    private TableColumn <RegisteredTournament,String> venueTC;
    @javafx.fxml.FXML
    private TextField tournamentIdTF;
    @javafx.fxml.FXML
    private TableView <RegisteredTournament>tournamentTable;
    @javafx.fxml.FXML
    private TableColumn<RegisteredTournament,String> budgetStatusTC;
    @javafx.fxml.FXML
    private TableColumn <RegisteredTournament,Integer> budgetTC;
    @javafx.fxml.FXML
    private TextField giveBudgetTF;

    ArrayList<RegisteredTournament> registeredTournamentArrayList;
    @javafx.fxml.FXML
    private TableColumn<RegisteredTournament,String> tournamentIdTC;
    @javafx.fxml.FXML
    private ComboBox<String> budgetStatusComboBox;
    @javafx.fxml.FXML
    private ComboBox<String>  enterVenueComboBox;
    @javafx.fxml.FXML
    private ComboBox<String>  enterTeamComboBox;
    @javafx.fxml.FXML
    private Label messageLable;

    @javafx.fxml.FXML
    public void initialize() {
        registeredTournamentArrayList =new ArrayList<RegisteredTournament>();
        enterTeamComboBox.getItems().addAll("Real Madrid","Barcelona","Argentina","Brazil");
        budgetStatusComboBox.getItems().addAll("Has Budget","Dont Have Budget");
        enterVenueComboBox.getItems().addAll("A","B","c");
        tournamentIdTC.setCellValueFactory(new PropertyValueFactory<RegisteredTournament,String>("tournamentID"));
        budgetStatusTC.setCellValueFactory(new PropertyValueFactory<RegisteredTournament,String>("budgetStatus"));
        venueTC.setCellValueFactory(new PropertyValueFactory<RegisteredTournament,String>("venue"));
        teamTC.setCellValueFactory(new PropertyValueFactory<RegisteredTournament,String>("teamName"));
        budgetTC.setCellValueFactory(new PropertyValueFactory<RegisteredTournament,Integer>("budget"));



    }

    @javafx.fxml.FXML
    public void addTournamentBTN(ActionEvent actionEvent) {

        /*String registerID, String teamName,
                String venue, String budgetStatus, int budget)*/


        RegisteredTournament registeredTournament= new RegisteredTournament(
                tournamentIdTF.getText(),
                enterTeamComboBox.getValue(),
                enterVenueComboBox.getValue(),
                budgetStatusComboBox.getValue(),
                Integer.parseInt(giveBudgetTF.getText())


        );
        //registeredTournamentArrayList.add(registeredTournament);

        //tournamentTable.getItems().addAll(registeredTournamentArrayList);
        //System.out.println(registeredTournament);
       try{
           File registeredTournamentFile = new File("RegisteredTournament.bin");
           FileOutputStream fos =new FileOutputStream(registeredTournamentFile);

           ObjectOutputStream oos=new ObjectOutputStream(fos);
           oos.writeObject(registeredTournament);
           oos.close();
           messageLable.setText("create successfully");

       } catch (Exception e) {
          e.printStackTrace();
       }

    }


    @javafx.fxml.FXML
    public void showTournamentListBTN(ActionEvent actionEvent) {
//       try{
//           File registeredTournamentFile = new File("RegisteredTournament.bin");
//
//           FileInputStream fis=new FileInputStream(registeredTournamentFile);
//           ObjectInputStream ois= new ObjectInputStream(fis);
//           while(true){
//               try{
//                   RegisteredTournament rt= (RegisteredTournament) ois.readObject();
//                   tournamentTable.getItems().add(rt);
//
//               } catch (EOFException eof) {
//
//                   break;
//               }
//           }
//
//       }catch (Exception e){
//           //
//       }
       try{
           File registerredTournamentFile =new File("Registered.bin");
           FileInputStream fis= new FileInputStream(registerredTournamentFile);
           ObjectInputStream ois = new ObjectInputStream(fis);

           while (true){

               try{
                   RegisteredTournament RT =(RegisteredTournament) ois.readObject();
                   tournamentTable.getItems().add(RT);

               } catch (EOFException e) {
                   break;
               }
           }

       } catch (Exception e) {
           throw new RuntimeException(e);
       }



    }
}