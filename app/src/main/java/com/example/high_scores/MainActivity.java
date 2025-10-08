package com.example.high_scores;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.*;


import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.nio.charset.StandardCharsets;
import java.text.CollationElementIterator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.io.*;


public class MainActivity extends AppCompatActivity {

    EditText txtTen, txtDiem;
    Button btnSave;
    TextView lblInfo;

    ArrayList<NguoiChoi> HighScores = new ArrayList<>();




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
        //Anh xa
        btnSave = findViewById(R.id.btnSave);
        txtTen  = findViewById(R.id.txtTen);
        txtDiem = findViewById(R.id.txtDiem);
        lblInfo = findViewById(R.id.lblInfo);

        Onload();


        btnSave.setOnClickListener(v -> {
            String ten = txtTen.getText().toString();
            int diem =  Integer.parseInt(txtDiem.getText().toString());
            themNguoiChoi(ten, diem);
            hienThiDanhSach();
            ghiFile(HighScores);
        });
    }
    void themNguoiChoi(String ten, int diem) {
        NguoiChoi moi = new NguoiChoi(ten, diem);
        // Them danh sach nguoi choi
        HighScores.add(moi);


        Collections.sort(HighScores,new Comparator<NguoiChoi>() {
            @Override
            public int compare(NguoiChoi o1, NguoiChoi o2) {
                return o2.diem - o1.diem;
            }
        });
        if (HighScores.size() > 3) {
            HighScores.subList(3, HighScores.size()).clear();
        }

    }

    private void ghiFile(ArrayList<NguoiChoi> highScores){
        try {
            FileOutputStream fos = openFileOutput("top3.txt", MODE_PRIVATE); // Ghi đè file
            StringBuilder line = new StringBuilder();
            for (NguoiChoi player : highScores) {
                line.append(player.ten).append(" - ").append(player.diem).append("\n");
            }
            fos.write(line.toString().getBytes());
            fos.close();
            Toast.makeText(MainActivity.this, "Đã lưu thành công!", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(MainActivity.this, "Thất bại!", Toast.LENGTH_SHORT).show();
            e.printStackTrace();
        }


    }
    private void Onload(){
        try{
            String line ="";
            StringBuilder content = new StringBuilder();
            FileInputStream is = openFileInput("top3.txt");
            InputStreamReader reader = new InputStreamReader(is, StandardCharsets.UTF_8);
            BufferedReader bf = new BufferedReader(reader);
            line = bf.readLine();
            while (line != null){
                content.append(line).append("\n");
                line = bf.readLine();
            }
            bf.close();
            lblInfo.setText(content.toString());
        }
        catch (Exception ex){
            Toast.makeText(MainActivity.this, "Thất bại!", Toast.LENGTH_SHORT).show();
            ex.printStackTrace();
        }

    }
    private void hienThiDanhSach() {
        lblInfo.setText("");
        for (NguoiChoi nc : HighScores) {
            lblInfo.append(nc.ten + " - " + nc.diem + "\n");
        }
    }
}







