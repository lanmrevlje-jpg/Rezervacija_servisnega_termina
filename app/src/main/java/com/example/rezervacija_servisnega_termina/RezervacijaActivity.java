package com.example.rezervacija_servisnega_termina;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.w3c.dom.Text;

import java.util.Calendar;
import java.util.Locale;

public class RezervacijaActivity extends AppCompatActivity {

    String izbranKontakt="";

    public void odpriZat (View view){
        Intent intent= new Intent(RezervacijaActivity.this, MainActivity.class);
        startActivity(intent);
    }
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_rezervacija);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        String kratica= getIntent().getStringExtra("naziv");
        int i=getIntent().getIntExtra("stevec", 0);

        TextView naslov=findViewById(R.id.textView);
        naslov.setText("Rezervacija * "+kratica);

        Spinner spinner=findViewById(R.id.spinner2);
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.vrednosti,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );
        spinner.setAdapter(adapter);
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String izbira = parent.getItemAtPosition(position).toString();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        TextView tvDatum=findViewById(R.id.editTextDate2);
        tvDatum.setOnClickListener(v -> {

            Calendar koledar = Calendar.getInstance();

            int leto = koledar.get(Calendar.YEAR);
            int mesec = koledar.get(Calendar.MONTH);
            int dan = koledar.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog dialog =
                    new DatePickerDialog(
                            this,

                            (view, year, month, dayOfMonth) -> {

                                int izbraniDan = dayOfMonth;
                                int izbraniMesec = month;
                                int izbranoLeto = year;

                                String datum = String.format(
                                        Locale.getDefault(),
                                        "%02d.%02d.%04d",
                                        dayOfMonth,
                                        month + 1,
                                        year
                                );

                                tvDatum.setText(datum);
                            },

                            leto,
                            mesec,
                            dan
                    );

            // Preprečimo izbiro preteklih datumov
            dialog.getDatePicker().setMinDate(
                    System.currentTimeMillis() - 1000
            );

            dialog.show();

        });
        TextView tvUra=findViewById(R.id.editTextTime);
        tvUra.setOnClickListener(v -> {

            Calendar koledar = Calendar.getInstance();

            int ura = koledar.get(Calendar.HOUR_OF_DAY);
            int minute = koledar.get(Calendar.MINUTE);

            TimePickerDialog dialog =
                    new TimePickerDialog(
                            this,

                            (view, hourOfDay, minuteOfHour) -> {

                                int izbranaUra = hourOfDay;
                                int izbraneMinute = minuteOfHour;

                                String cas = String.format(
                                        Locale.getDefault(),
                                        "%02d:%02d",
                                        hourOfDay,
                                        minuteOfHour
                                );

                                tvUra.setText(cas);
                            },

                            ura,
                            minute,
                            true
                    );

            dialog.show();

        });
        RadioGroup Kontakt=findViewById(R.id.grupa);

        Kontakt.setOnCheckedChangeListener(
                (group, checkedId) -> {

                    if (checkedId == R.id.radioButton) {

                        izbranKontakt = "E-pošta";

                    } else if (checkedId == R.id.radioButton2) {

                        izbranKontakt = "Telefonski klic";

                    } else if (checkedId == R.id.radioButton3) {

                        izbranKontakt = "SMS";

                    }

                    Toast.makeText(
                            this,
                            "Izbrali ste: " + izbranKontakt,
                            Toast.LENGTH_SHORT
                    ).show();

                }
        );
        TextView ime=findViewById(R.id.editTextTextEmailAddress);
        TextView email=findViewById(R.id.editTextTextEmailAddress2);
        TextView tel=findViewById(R.id.editTextPhone);
        TextView opis=findViewById(R.id.editTextTextMultiLine2);

        Button gumb=findViewById(R.id.button2);
        gumb.setOnClickListener(v -> {
            String imeS=ime.getText().toString();
            String emailS=email.getText().toString();
            String telS=tel.toString();
            String opisS=opis.toString();
            if(imeS.isEmpty()||emailS.isEmpty()||telS.isEmpty()||opisS.isEmpty()||spinner.getTouchables().isEmpty()||izbranKontakt.isEmpty()||tvUra.getTouchables().isEmpty()||tvDatum.getTouchables().isEmpty()){
                Toast.makeText(this, "Vnesite vse podatke", Toast.LENGTH_LONG).show();
            }
            else{
                String naziv = getIntent().getStringExtra("naziv");
                String poseg = spinner.getSelectedItem().toString();
                String datum = tvDatum.getText().toString();
                String ura = tvUra.getText().toString();
                String povzetek = "Naprava: " + naziv + "\n\n" +
                                "Vrsta posega: " + poseg + "\n\n" +
                                "Ime: " + imeS + "\n\n" +
                                "Email: " + emailS + "\n\n" +
                                "Datum: " + datum + "\n\n" +
                                "Ura: " + ura + "\n\n" +
                                "Način kontakta: " + izbranKontakt;
                new AlertDialog.Builder(this).setTitle("Potrditev").setMessage(povzetek)
                        .setPositiveButton(
                                "POTRDI",
                                (dialog, which) -> {

                                    Toast.makeText(
                                            this,
                                            "Rezervacija je uspešno oddana!",
                                            Toast.LENGTH_LONG
                                    ).show();

                                }
                        )
                        .setNegativeButton(
                                "PREKLIČI",
                                (dialog, which) -> {

                                    dialog.dismiss();

                                }
                        ).show();
            }

        });

    }
}