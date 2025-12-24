package org.lcsda.lcsda;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class Dashboard extends AppCompatActivity implements View.OnClickListener {

    public CardView com, sermon;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        sermon = (CardView) findViewById(R.id.sermon);
        com = (CardView) findViewById(R.id.com);

        sermon.setOnClickListener(this);
        com.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        Intent i;

        switch (view.getId()){
            case R.id.sermon:
                i = new Intent(this,Sermon.class);
                startActivity(i);
                break;
                case R.id.com:
                i = new Intent(this,Community.class);
                startActivity(i);
                break;
        }
    }
}
