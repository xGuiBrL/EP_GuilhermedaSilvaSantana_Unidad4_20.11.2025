package com.example.ep_guilhermedasilvasantana_unidad4_20112025;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

import java.util.List;

public class EmpresaAdapter extends ArrayAdapter<Empresa> {

    public EmpresaAdapter(Context context, List<Empresa> productos) {
        super(context, 0, productos);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_list, parent, false);
        }

        Empresa e = getItem(position);

        TextView txtEmpresa = convertView.findViewById(R.id.txtEmpresa);
        TextView txtAbreviatura = convertView.findViewById(R.id.txtAbreviatura);
        TextView txtTelefonos = convertView.findViewById(R.id.txtTelefonos);
        TextView txtDomicilio = convertView.findViewById(R.id.txtDomicilio);
        TextView txtObservaciones = convertView.findViewById(R.id.txtObservaciones);
        TextView txtContacto = convertView.findViewById(R.id.txtContacto);
        TextView txtIds = convertView.findViewById(R.id.txtIds);

        if (e != null) {
            txtEmpresa.setText(e.getNombre());
            txtAbreviatura.setText(e.getAbreviatura());
            txtTelefonos.setText(String.format(e.getTelefonos()));
            txtDomicilio.setText(String.format(e.getDomicilio()));
            txtObservaciones.setText(String.format(e.getObservaciones()));
            txtContacto.setText(String.format(e.getContacto()));
            txtIds.setText(String.format("ID: %d", e.getIdEmpresa()));
        }

        return convertView;
    }
}