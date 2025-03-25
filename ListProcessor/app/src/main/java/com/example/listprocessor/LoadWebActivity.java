package com.example.listprocessor;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.StrictMode;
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
import java.net.URL;
import java.util.Scanner;

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class LoadWebActivity extends AppCompatActivity {

    @Inject
    BoatList the_list;  // Reference to singleton string list object

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_load_web);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
    }
    public void boatWeb(View view) {

        // Setting up the Widgets

        EditText etd1;
        TextView tvd1;
        String interiorWeb;

        etd1 = findViewById(R.id.text_web);
        tvd1 = findViewById(R.id.boat_web);

        interiorWeb = etd1.getText().toString();

        // Uses the statement to advise the user if the current content of the list is empty

        if(interiorWeb.isEmpty()){
            tvd1.setText("Enter a URL link in the space provided");
            return;
        }

        tvd1.setText("");

        // Try/Catch statement checks if the URL Link is found and valid
        // Prevents the app from crashing

        try {

            URL file_url = new URL(interiorWeb);
            Scanner fsc = new Scanner(file_url.openStream());

            the_list.clear();

            // The "while" loop helps run through each line and collect the boat details
            // The user won't know the size of the file, so it is essential to read every data

            while (fsc.hasNextLine()) {

                Boat boat = new Boat();

                // An extra try/catch statement controls the error while reading process
                // This helps avoid errors like displaying null values or looping an empty line

                try {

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

                    tvd1.append("Make: " + boat.getMake() + "\n"
                            + "Registration #: " + boat.getRegNum() + "\n"
                            + "Year: " + boat.getYear() + "\n"
                            + "Length: " + boat.getLength() + "ft." + "\n"
                            + "Beam: " + boat.getBeam() + "in." + "\n"
                            + "Fuel: " + boat.getFuel() + "\n"
                            + "Price: $" + boat.getPrice() + "\n");
                }
                catch(Exception e){
                    hideKeyboard();
                    Snackbar.make(findViewById(R.id.myCoordinatorLayout),
                            "Error Loading the File",
                            Snackbar.LENGTH_SHORT).show();
                }
            }

            fsc.close();

            hideKeyboard();
            Snackbar.make(findViewById(R.id.myCoordinatorLayout),
                    "A Collection of Boats Has Been Loaded",
                    Snackbar.LENGTH_SHORT).show();

        }
        catch (Exception e)
        {
            tvd1.setText("Make sure that it is a valid URL link");

            hideKeyboard();
            Snackbar.make(findViewById(R.id.myCoordinatorLayout),
                    "URL Link Does Not Exist",
                    Snackbar.LENGTH_SHORT).show();
        }

        // Sample URL Link: https://web.njit.edu/~jcg65/boat-project.txt

    } // End boatWeb
    private void hideKeyboard() {

        // This method dismisses the soft keyboard
        // Useful to make the SnackBar message visible

        Context context = getCurrentFocus().getContext();

        InputMethodManager inputMethodManager =
                (InputMethodManager)
                        context.getSystemService(Activity.INPUT_METHOD_SERVICE);

        if (inputMethodManager != null)
            inputMethodManager.hideSoftInputFromWindow(getWindow().getDecorView().getWindowToken(), 0);

    } // End hideKeyboard

} // End LoadWebActivity

