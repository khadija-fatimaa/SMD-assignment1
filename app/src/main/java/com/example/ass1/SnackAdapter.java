package com.example.ass1;

import android.content.Context;
import android.view.*;
import android.widget.*;
import androidx.annotation.*;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;

// Custom ArrayAdapter for the Snacks ListView.
// Quantities are stored in an int[] so they survive list scrolling/recycling.
public class SnackAdapter extends ArrayAdapter<Snack> {

    private final ArrayList<Snack> snackList;
    private final int[] quantities;

    public SnackAdapter(Context context, ArrayList<Snack> snackList) {
        super(context, 0, snackList);
        this.snackList = snackList;
        this.quantities = new int[snackList.size()];
    }

    public int getQuantity(int pos) { return quantities[pos]; }

    @NonNull @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        ViewHolder h;
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_snack, parent, false);
            h = new ViewHolder();
            h.image    = convertView.findViewById(R.id.snackImage);
            h.name     = convertView.findViewById(R.id.snackName);
            h.price    = convertView.findViewById(R.id.snackPrice);
            h.qty      = convertView.findViewById(R.id.snackQty);
            h.btnPlus  = convertView.findViewById(R.id.btnPlus);
            h.btnMinus = convertView.findViewById(R.id.btnMinus);
            convertView.setTag(h);
        } else {
            h = (ViewHolder) convertView.getTag();
        }

        Snack s = snackList.get(position);
        h.image.setImageResource(s.getImageResId());
        h.name.setText(s.getName());
        h.price.setText(String.format("$%.2f", s.getPrice()));
        h.qty.setText(String.valueOf(quantities[position]));

        // Clear old listeners first to avoid stale callbacks on recycled rows
        h.btnPlus.setOnClickListener(null);
        h.btnMinus.setOnClickListener(null);

        h.btnPlus.setOnClickListener(v -> {
            quantities[position]++;
            h.qty.setText(String.valueOf(quantities[position]));
        });
        h.btnMinus.setOnClickListener(v -> {
            if (quantities[position] > 0) {
                quantities[position]--;
                h.qty.setText(String.valueOf(quantities[position]));
            }
        });
        return convertView;
    }

    private static class ViewHolder {
        ImageView image;
        TextView name, price, qty;
        MaterialButton btnPlus, btnMinus;
    }
}