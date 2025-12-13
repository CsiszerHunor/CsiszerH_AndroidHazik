package com.example.contextmenuhf;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;

public class ColorAdapter extends ArrayAdapter<SimpleItem> {

    public ColorAdapter(@NonNull Context context, List<SimpleItem> items) {
        super(context, 0, items);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(android.R.layout.simple_list_item_1, parent, false);
        }

        SimpleItem item = getItem(position);
        TextView textView = convertView.findViewById(android.R.id.text1);

        if (item != null) {
            textView.setText(item.getText());
            textView.setTextColor(item.getColor());
        }

        return convertView;
    }
}
