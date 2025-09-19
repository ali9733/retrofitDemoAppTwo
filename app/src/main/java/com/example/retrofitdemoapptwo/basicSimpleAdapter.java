package com.example.retrofitdemoapptwo;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.SimpleAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.retrofitdemoapptwo.databinding.SingleItemBinding;

import java.util.List;
import java.util.Map;

public class basicSimpleAdapter extends ArrayAdapter<sampleModel>
{
    LayoutInflater inflater;
    Context context;
    List<sampleModel> lists;


    public basicSimpleAdapter(@NonNull Context context, int resource, @NonNull List<sampleModel> lists)
    {
        super(context, resource, lists);
        this.context=context;
        this.lists=lists;
        inflater=LayoutInflater.from(context);
    }

    @Override
    public int getCount()
    {
        return lists.size();
    }

    View view;
    SingleItemBinding binding;
    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent)
    {


        if (convertView == null) {
            // Inflate using ViewBinding if convertView is null
            binding = SingleItemBinding.inflate(inflater, parent, false);
            convertView = binding.getRoot();
            convertView.setTag(binding);
        } else {
            // Reuse the binding from convertView's tag
            binding = (SingleItemBinding) convertView.getTag();
        }
        final  sampleModel model=lists.get(position);

       binding.singleId.setText(String.valueOf(model.getId()));
       binding.singleNameId.setText(model.getName());
       binding.singleUsernameId.setText(model.getUsername());
       binding.singleEmailId.setText(model.getEmail());
       binding.singleWebsiteId.setText(model.getWebsite());
       binding.singlePhoneId.setText(model.getPhone());

       if (model.getAddress()!=null &&model.getCompany()!=null)
       {

           binding.singleCompanyNameId.setText(model.getCompany().getName());
           binding.singleCatchPhraseId.setText(model.getCompany().getCatchPhrase());
           binding.singleBsId.setText(model.getCompany().getBs());


           binding.singleStreetId.setText(model.getAddress().getStreet());
           binding.singleSuitId.setText(model.getAddress().getSuite());
           binding.singleCityId.setText(model.getAddress().getCity());
           binding.singleZipcodeId.setText(model.getAddress().getZipcode());

           binding.singleLatId.setText(model.getAddress().getGeo().getLat());
           binding.singleLangId.setText(model.getAddress().getGeo().getLng());


       }


        return convertView;
    }
}
