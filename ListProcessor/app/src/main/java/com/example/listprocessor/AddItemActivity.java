package com.example.listprocessor;

import android.app.Activity;
import android.content.Context;
import android.content.res.AssetManager;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.snackbar.Snackbar;

import java.util.Scanner;

import dagger.hilt.android.AndroidEntryPoint;
import javax.inject.Inject;

@AndroidEntryPoint
public class AddItemActivity extends AppCompatActivity {

    @Inject
    BoatList the_list;  // Reference to singleton string list object

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_item);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public void addBoat (View view) {

        // Setting up the Widgets

        EditText etd2;
        TextView tvd2;
        String interiorFile;

        etd2 = findViewById(R.id.add_boat);
        tvd2 = findViewById(R.id.boat_assets);

        interiorFile = etd2.getText().toString();

        // Uses the statement to advise the user if the current content of the list is empty

        if(interiorFile.isEmpty()) {
            tvd2.setText("Enter a valid Assets File");
            return;
        }

        tvd2.setText("");

        // Try/Catch statement checks if the assets file is found and valid
        // Prevents the app from crashing

        try {
            AssetManager aMR = getAssets();
            Scanner fsc = new Scanner(aMR.open(interiorFile));

            Boat boat = new Boat();

            // Uses the "fsc" scanner to read each line and sets up a given boat property
            // Every data will correspond to their correct attribute of the boat class

            boat.setMake(fsc.nextLine());
            boat.setRegNum(fsc.nextLine());
            boat.setYear(Integer.parseInt(fsc.nextLine()));
            boat.setLength(Integer.parseInt(fsc.nextLine()));
            boat.setBeam(Integer.parseInt(fsc.nextLine()));
            boat.setFuel(fsc.nextLine());
            boat.setPrice(Double.parseDouble(fsc.nextLine()));

            the_list.add(boat);

            // Every boat property is retrieved using the getter method to display it
            // It's set up in a format that is neater and presentable

            tvd2.append("Make: " + boat.getMake() + "\n"
                    + "Registration #: " + boat.getRegNum() + "\n"
                    + "Year: " + boat.getYear() + "\n"
                    + "Length: " + boat.getLength() + "ft." + "\n"
                    + "Beam: " + boat.getBeam() + "in." + "\n"
                    + "Fuel: " + boat.getFuel() + "\n"
                    + "Price: $" + boat.getPrice() + "\n\n");

            hideKeyboard();
            Snackbar.make(findViewById(R.id.myCoordinatorLayout),
                    "The Boat was Successfully added",
                    Snackbar.LENGTH_SHORT).show();
        }
        catch (Exception e){

            tvd2.setText("Make sure the assets file is existent" + "\n" + "and correctly written");
            hideKeyboard();
            Snackbar.make(findViewById(R.id.myCoordinatorLayout),
                    "Assets File Does Not Exist",
                    Snackbar.LENGTH_SHORT).show();
        }

        // Sample Assets File:
        // a1-addboat.txt
        // BentleyPontoons.txt
        // Karnic.txt
        // Phinisi.txt
        // QuickSilver.txt

    }
    private void hideKeyboard(){

        // This method dismisses the soft keyboard
        // Useful to make the SnackBar message visible

        Context context = getCurrentFocus().getContext();

        InputMethodManager inputMethodManager =
                (InputMethodManager)
                        context.getSystemService(Activity.INPUT_METHOD_SERVICE);

        if (inputMethodManager != null)
            inputMethodManager.hideSoftInputFromWindow(getWindow().getDecorView().getWindowToken(), 0);

    }

} // End AddItemActivity
