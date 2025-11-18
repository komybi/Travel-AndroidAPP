package com.example.travel;

import android.content.ActivityNotFoundException;
import android.content.ContentValues;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.speech.RecognizerIntent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class demo extends AppCompatActivity {

    protected static final int RESULT_SPEECH = 121;
    private DBHelper dbHelper;
    private TextView textView;
    private EditText usersComment;
    private Button speak;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_demo);

        // Initialize the database helper
        dbHelper = new DBHelper(this);

        // Initialize views
        textView = findViewById(R.id.textView);
        usersComment = findViewById(R.id.usersComment);
        speak = findViewById(R.id.speak);

        // Set up the speech recognition button
        speak.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);
                intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);
                intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE, "en-US");
                try {
                    startActivityForResult(intent, RESULT_SPEECH);
                    usersComment.setText("");
                } catch (ActivityNotFoundException e) {
                    Toast.makeText(getApplicationContext(), "Your device doesn't support speech", Toast.LENGTH_SHORT).show();
                    e.printStackTrace();
                }
            }
        });

        // Display all comments from SQLite on activity start
        displayComments();
    }

    public void goBackButton(View view) {
        startActivity(new Intent(this, MainActivity.class));
    }

    public void write(View view) {
        EditText usersName = findViewById(R.id.usersName);
        String comment = usersName.getText().toString() + ": " + usersComment.getText().toString();
        saveCommentToDatabase(comment);
    }

    // Save the comment to the SQLite database
    private void saveCommentToDatabase(String comment) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(DBHelper.COLUMN_COMMENT, comment);

        long result = db.insert(DBHelper.TABLE_NAME, null, contentValues);
        if (result == -1) {
            Toast.makeText(this, "Failed to insert comment", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Comment added", Toast.LENGTH_SHORT).show();
        }

        // Refresh the displayed comments
        displayComments();
    }

    // Display all comments in the TextView
    private void displayComments() {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + DBHelper.TABLE_NAME, null);
        StringBuilder comments = new StringBuilder();

        // Loop through the cursor to append all comments
        while (cursor.moveToNext()) {
            int commentIndex = cursor.getColumnIndex(DBHelper.COLUMN_COMMENT);
            if (commentIndex != -1) {  // Ensure column exists
                String comment = cursor.getString(commentIndex);
                comments.append(comment).append("\n");
            }
        }

        textView.setText(comments.toString());
        cursor.close();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        switch (requestCode) {
            case RESULT_SPEECH:
                if (resultCode == RESULT_OK && data != null) {
                    ArrayList<String> text = data.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS);
                    usersComment.setText(text.get(0));
                }
                break;
        }
    }
}
