package com.example.currencylist;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;

public class CurrencyAdapter extends ArrayAdapter<CurrencyItem> {

    public CurrencyAdapter(@NonNull Context context, List<CurrencyItem> items) {
        super(context, 0, items);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.list_item_currency, parent, false);
        }

        CurrencyItem item = getItem(position);

        ImageView ivFlag = convertView.findViewById(R.id.ivFlag);
        TextView tvCode = convertView.findViewById(R.id.tvCode);
        TextView tvName = convertView.findViewById(R.id.tvName);
        TextView tvBuyPrice = convertView.findViewById(R.id.tvBuyPrice);
        TextView tvSellPrice = convertView.findViewById(R.id.tvSellPrice);

        if (item != null) {
            ivFlag.setImageResource(item.getFlagResId());
            tvCode.setText(item.getCode());
            tvName.setText(item.getName());

            tvBuyPrice.setText(item.getBuyPrice() + " RON");
            tvSellPrice.setText(item.getSellPrice() + " RON");
        }

        return convertView;
    }
}
