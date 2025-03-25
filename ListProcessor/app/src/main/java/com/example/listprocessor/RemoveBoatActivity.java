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
public class RemoveBoatActivity extends AppCompatActivity {

    @Inject
    BoatList the_list;  // Reference to singleton string list object

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_remove_boat);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    public void removeBoat (View view){

        // Setting up the Widgets

        EditText etd4;
        TextView tvd4;
        String regNumInsert;

        etd4 = findViewById(R.id.remove_boat);
        tvd4 = findViewById(R.id.boat_out);

        regNumInsert = etd4.getText().toString();

        // Uses the statement to advise the user if the current content of the list is empty

        if(regNumInsert.isEmpty()){
            tvd4.setText("Enter a Registration Number");
            return;
        }

        tvd4.setText("");

        // Calls a method to perform a search through each index at the list
        // Written as an "int" since it will return numeric values of each index on the list

        int boatLocated = sequentialSearch(regNumInsert);

        // A condition is used to append a message error for unsuccessful search
        // Ensures that no invalid actions are performed while the program runs

        if(boatLocated == -1){
            tvd4.append("Enter an existing registration number" + "\n"
                    + "with the correct format");

            Snackbar.make(findViewById(R.id.myCoordinatorLayout),
                    "Boat Registration # " + regNumInsert
                            + " not detected",
                    Snackbar.LENGTH_SHORT).show();
            return;
        }

        // The variable "deleteBoat" holds a reference to a boat object while removing the element

        Boat deleteBoat = the_list.remove(boatLocated);

        tvd4.append("The boat has been removed:" + "\n" + deleteBoat.boatFormat());

        hideKeyboard();
        Snackbar.make(findViewById(R.id.myCoordinatorLayout),
                "The Boat Successfully removed",
                Snackbar.LENGTH_SHORT).show();
    }
    public int sequentialSearch (String regNum){
        int i;

        // The loop tracks each index and retrieves it once it is found
        // It compares the registration number with "regNum" variable to verify if it matches

        for(i = 0; i < the_list.size(); i++){
            if(the_list.get(i).getRegNum().equals(regNum)){
                return i;
            }
        }

        // Since -1 is not a valid index value, it is used to demonstrate that no match was found

        return -1;
    }

    private void hideKeyboard(){
        Context context = getCurrentFocus().getContext();

        // This method dismisses the soft keyboard
        // Useful to make the SnackBar message visible

        InputMethodManager inputMethodManager =
                (InputMethodManager)
                        context.getSystemService(Activity.INPUT_METHOD_SERVICE);

        if (inputMethodManager != null)
            inputMethodManager.hideSoftInputFromWindow(getWindow().getDecorView().getWindowToken(), 0);

    }

} // End RemoveBoatActivity