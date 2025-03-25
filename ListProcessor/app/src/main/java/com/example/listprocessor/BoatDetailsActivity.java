package com.example.listprocessor;

import android.app.Activity;
import android.content.Context;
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

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class BoatDetailsActivity extends AppCompatActivity {

    @Inject
    BoatList the_list;  // Reference to singleton string list object

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_boat_details);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    public void showBoat(View view){

        // Setting up the Widgets

        EditText etd3;
        TextView tvd3;
        String regNumText;

        etd3 = findViewById(R.id.reg_boat);
        tvd3 = findViewById(R.id.boat_details);

        regNumText = etd3.getText().toString();

        // Uses the statement to advise the user if the current content of the list is empty

        if(regNumText.isEmpty()){
            tvd3.setText("Enter a Registration Number");
            return;
        }

        tvd3.setText("");

        // Calls a method to perform a search through each index at the list
        // Written as an "int" since it will return numeric values of each index on the list

        int boatLocated = sequentialSearch(regNumText);

        // The condition is set to make sure the search was successful and retrieved
        // Makes "chosenBoat" to be a reference to the boat object and can be used for display

        if (boatLocated != -1) {
            Boat chosenBoat = the_list.get(boatLocated);

            int beamFeet = chosenBoat.getBeam() / 12;
            int beamInches = chosenBoat.getBeam() % 12;

            // The methods "getAge" and "getLuxuryTax" is called to specify the condition further

            int age = chosenBoat.getAge();
            double luxuryTax = chosenBoat.getLuxuryTax();

            // Every boat property is retrieved using the getter method to display it
            // It's set up in a format that is neater and presentable

            tvd3.append("Make: " + chosenBoat.getMake() + "\n"
                    + "Registration #: " + chosenBoat.getRegNum() + "\n"
                    + "Year: " + chosenBoat.getYear() + "\n"
                    + "Length: " + chosenBoat.getLength() + "ft." + "\n"
                    + "Beam: " + beamFeet + "ft " + beamInches + "in." + "\n"
                    + "Fuel: " + chosenBoat.getFuel() + "\n"
                    + "Price: $" + chosenBoat.getPrice() + "\n");

            // Makes additional condition checks to organize the output properly and more specific

            if (age == 0){
                tvd3.append("Age: Brand New" + "\n");
            }
            else {
                tvd3.append("Age: " + age + " years old" + "\n");
            }

            if (luxuryTax > 0){
                tvd3.append("Luxury Tax: $" + luxuryTax);
            }
            else {
                tvd3.append("No Luxury Tax");
            }
        }
        else {
            tvd3.append("Enter an existing registration number" + "\n"
                    + "with the correct format");

            hideKeyboard();
            Snackbar.make(findViewById(R.id.myCoordinatorLayout),
                    "Boat Registration # " + regNumText
                            + " not detected",
                    Snackbar.LENGTH_SHORT).show();
        }
    }
    public int sequentialSearch(String regNum){
        int i;

        // The loop tracks each index and retrieves it once it is found
        // It compares the registration number with "regNum" variable to verify if it matches

        for(i = 0; i < the_list.size(); i++){
            if (the_list.get(i).getRegNum().equals(regNum)){
                return i;
            }
        }

        // Since -1 is not a valid index value, it is used to demonstrate that no match was found

        return -1;
    }
    private void hideKeyboard() {

        // This method dismisses the soft keyboard
        // Useful to make the SnackBar message visible

        Context context = getCurrentFocus().getContext();

        InputMethodManager inputMethodManager =
                (InputMethodManager)
                        context.getSystemService(Activity.INPUT_METHOD_SERVICE);

        if (inputMethodManager != null)
            inputMethodManager.hideSoftInputFromWindow(getWindow().getDecorView().getWindowToken(), 0);

    }

} // BoatDetailsActivity