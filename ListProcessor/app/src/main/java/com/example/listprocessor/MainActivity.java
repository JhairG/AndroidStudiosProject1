package com.example.listprocessor;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import javax.inject.Inject;
import dagger.hilt.android.AndroidEntryPoint;

//////////////////////////////////////////////////////////////////////////////////////
//                                                                                  //
//                                                                                  //
//          Jhair Gutierrez                                                         //
//          IT114, Section 008                                                      //
//          Dr. Halper                                                              //
//          App Project #1                                                          //
//          Mar. 27, 2025                                                           //
//                                                                                  //
//          This app is designed to manage a list of boats that are collected       //
//          by other sources and access its information. The app will contain       //
//          multiple options that can either display its results on the main        //
//          Textview or perform other activities that can alter the content of      //
//          the current list. This involves loading collections of boats from       //
//          the Web Browser, add specific ones from a private assets folder,        //
//          display a boat's details, remove them, calculate the average price      //
//          and display the ones that use Diesel. It is expected to provide         //
//          warnings messages or specifications on invalid input texts for          //
//          better functionality and avoiding crashes while operating the app.      //
//                                                                                  //
//                                                                                  //
//////////////////////////////////////////////////////////////////////////////////////

@AndroidEntryPoint
public class MainActivity extends AppCompatActivity {

    @Inject
    BoatList the_list;   // Reference to singleton boat list object

    private TextView tv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Toolbar myToolbar = (Toolbar) findViewById(R.id.my_toolbar);
        setSupportActionBar(myToolbar);

            tv = (TextView) findViewById(R.id.text_main);

    } // end onCreate

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {

        // Inflate the menu; this adds items to the action bar if it is present.

        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        // Handle action bar item clicks here. The action bar will
        // automatically handle clicks on the Home/Up button, so long
        // as you specify a parent activity in AndroidManifest.xml.

        int id = item.getItemId();

        // noinspection SimplifiableIfStatement

        if (id == R.id.action_settings) {
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    public void onOption1(MenuItem i) // Show the list
    {
        int j;

        tv.setText("");

        // Uses the statement to indicate if the current content of the list is empty

        if (the_list.isEmpty()){
            tv.setText("No Boat Information to Display");
            return;
        }

        // The loop uses a method "boatFormat" to display the boat details in a specific format.
        // It separates the formatting logic from the Textview code without extending the statements.

        for (j=0; j < the_list.size(); j++){
            tv.append(the_list.get(j).boatFormat() + "\n");
        }
    } // end onOption1

    public void onOption2(MenuItem i) // Loads Boat Collection from Web Text File
    {
        startActivity(new Intent(this, LoadWebActivity.class));

    } // end onOption2

    public void onOption3(MenuItem i) // Adds a Boat from Assets File
    {
        startActivity(new Intent(this, AddItemActivity.class));

    } // end onOption3
    public void onOption4(MenuItem i) // Shows Details of the Boat
    {
        startActivity(new Intent(this, BoatDetailsActivity.class));

    } // end onOption4
    public void onOption5(MenuItem i) // Removes a Current Boat
    {
        startActivity(new Intent(this, RemoveBoatActivity.class));

    } // end onOption5
    public void onOption6(MenuItem i) // Displays Average Price
    {
        double totalPrice = 0;
        int l;

        // Uses the statement to indicate if the current content of the list is empty

        if(the_list.isEmpty()){
            tv.setText("The list is empty." + "\n" + "Unable to calculate average price");
            return;
        }

        // Using "the_list" to access elements of the boat object while looping each index
        // This statement should always return true, no matter what the list size is

        for(l = 0; l < the_list.size(); l++){
            totalPrice += the_list.get(l).getPrice();
        }

        double avgPrice = totalPrice / the_list.size();

        tv.setText("Average Boat Price: $" + String.format ("%.2f", avgPrice));

    } // end onOption6

    public void onOption7(MenuItem i) // Display Diesel Boats
    {
        int dieselNumber = 0;
        int t;

        // Uses the statement to indicate if the current content of the list is empty

        if (the_list.isEmpty()){
            tv.setText("The list is empty." + "\n" + "Unable to detect diesel boats");
            return;
        }

        // Loops each index (row) on the list to search boats with diesel fuel
        // Uses the "equalsIgnoreCase" to return true, regardless of uppercase or lowercase letters

        for(t =0; t < the_list.size(); t++){
            if(the_list.get(t).getFuel().equalsIgnoreCase("Diesel")){
                dieselNumber++;
            }
        }

        tv.setText("Total Number of Diesel Boats: " + dieselNumber);

    } // end onOption7

} // end MainActivity