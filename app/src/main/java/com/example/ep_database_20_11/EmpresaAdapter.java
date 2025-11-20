package com.example.ep_database_20_11;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import java.util.List;

public class EmpresaAdapter extends ArrayAdapter<Empresa> {
    public EmpresaAdapter(Context context, List<Empresa> empresa)
    {
        super(context, 0, empresa);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent)
    {
        if(convertView == null)
        {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_empresa, parent, false);
        }
        Empresa e = getItem(position);
        TextView txtEmpresa = convertView.findViewById(R.id.txtEmpresa);
        TextView txtTelefono = convertView.findViewById(R.id.txtTelefono);
        TextView txtNombre = convertView.findViewById(R.id.txtNombre);
        TextView txtAbreviatura = convertView.findViewById(R.id.txtAbreviatura);
        TextView txtDomicilio = convertView.findViewById(R.id.txtDomicilio);

        TextView txtObservaciones = convertView.findViewById(R.id.txtObservaciones);
        TextView txtContacto = convertView.findViewById(R.id.txtContacto);








        return convertView;
    }
}
