package com.example.ep_francoavaro_20_11_2025_u4;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import java.util.List;

public class EmpresaAdapter extends ArrayAdapter<Empresa> {

    public EmpresaAdapter(@NonNull Context context, List<Empresa> empresas) {
        super(context, 0, empresas);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.item_empresa, parent, false);
        }

        Empresa empresa = getItem(position);

        TextView txtNombre = convertView.findViewById(R.id.tvNombreEmpresa);
        TextView txtTelefonos = convertView.findViewById(R.id.tvTelefonoEmpresa);
        TextView txtDomicilio = convertView.findViewById(R.id.tvDomicilioEmpresa);
        TextView txtObservaciones = convertView.findViewById(R.id.tvObservacionesEmpresa);
        TextView txtContacto = convertView.findViewById(R.id.tvContactoEmpresa);
        TextView txtAbreviatura = convertView.findViewById(R.id.tvAbreviaturaEmpresa);

        txtNombre.setText(empresa.getNombre());
        txtTelefonos.setText(empresa.getTelefonos());
        txtDomicilio.setText(empresa.getDomicilio());
        txtObservaciones.setText(empresa.getObservaciones());
        txtContacto.setText(empresa.getContacto());
        txtAbreviatura.setText(empresa.getAbreviatura());

        if(empresa.getEstado() == 0) {
            txtNombre.setTextColor(Color.RED);
        } else {
            txtNombre.setTextColor(Color.BLACK);
        }

        return convertView;
    }
}