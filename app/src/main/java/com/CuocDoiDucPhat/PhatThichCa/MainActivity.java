package com.CuocDoiDucPhat.PhatThichCa;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import android.view.View;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.cardview.widget.CardView;
import android.widget.ArrayAdapter;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.Calendar;
import java.util.Date;

public class MainActivity extends AppCompatActivity {

    private EditText editTextDate;
    private Spinner spinnerFormat;
    private AppCompatButton btnFormat, btnCopyDateCraft, btnShareDateCraft;
    private CardView cardDateCraftResult;
    private TextView textDateCraftResult;
    private Calendar selectedCal = null;
    private String formattedDate = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextDate = findViewById(R.id.editTextDate);
        spinnerFormat = findViewById(R.id.spinnerFormat);
        btnFormat = findViewById(R.id.btnFormat);
        btnCopyDateCraft = findViewById(R.id.btnCopyDateCraft);
        btnShareDateCraft = findViewById(R.id.btnShareDateCraft);
        cardDateCraftResult = findViewById(R.id.cardDateCraftResult);
        textDateCraftResult = findViewById(R.id.textDateCraftResult);

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this, R.array.date_formats, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerFormat.setAdapter(adapter);

        editTextDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                pickDate();
            }
        });

        btnFormat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                formatDate();
            }
        });

        btnCopyDateCraft.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyFormattedDate();
            }
        });

        btnShareDateCraft.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareFormattedDate();
            }
        });
    }

    private void pickDate() {
        Calendar cal = Calendar.getInstance();
        DatePickerDialog dpd = new DatePickerDialog(this, (view, year, month, day) -> {
            selectedCal = Calendar.getInstance();
            selectedCal.set(year, month, day);
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
            editTextDate.setText(sdf.format(selectedCal.getTime()));
        }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH));
        dpd.show();
    }

    private void formatDate() {
        if (selectedCal == null) {
            Toast.makeText(this, "Please select a date first.", Toast.LENGTH_SHORT).show();
            return;
        }
        String formatChoice = spinnerFormat.getSelectedItem().toString();
        String pattern;
        switch (formatChoice) {
            case "YYYY-MM-DD":
                pattern = "yyyy-MM-dd";
                break;
            case "MM/DD/YY":
                pattern = "MM/dd/yy";
                break;
            case "DD MMM YYYY":
                pattern = "dd MMM yyyy";
                break;
            case "MMMM d, yyyy":
                pattern = "MMMM d, yyyy";
                break;
            case "Custom: DD-MM-YYYY":
                pattern = "dd-MM-yyyy";
                break;
            default:
                pattern = "yyyy-MM-dd";
        }
        SimpleDateFormat outFormat = new SimpleDateFormat(pattern, Locale.getDefault());
        formattedDate = outFormat.format(selectedCal.getTime());
        textDateCraftResult.setText("Result: " + formattedDate);
        cardDateCraftResult.setVisibility(View.VISIBLE);
    }

    private void copyFormattedDate() {
        if (TextUtils.isEmpty(formattedDate)) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("DateCraft Result", formattedDate);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareFormattedDate() {
        if (TextUtils.isEmpty(formattedDate)) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, formattedDate);
        startActivity(Intent.createChooser(shareIntent, "Share formatted date"));
    }
}