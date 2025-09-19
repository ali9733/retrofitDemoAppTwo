package com.example.retrofitdemoapptwo;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.retrofitdemoapptwo.databinding.ActivityMainBinding;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class MainActivity extends AppCompatActivity
{
        ActivityMainBinding binding;
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        binding=ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setRetrofitAdapter();
    }

    private void setRetrofitAdapter()
    {

        Retrofit retrofit=new Retrofit.Builder()
                .baseUrl("https://jsonplaceholder.typicode.com/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        retrofitApi retrofitapi=retrofit.create(retrofitApi.class);
        Call<List<sampleModel>> call=retrofitapi.getAllDatas();
        call.enqueue(new Callback<List<sampleModel>>() {
            @Override
            public void onResponse(Call<List<sampleModel>> call, Response<List<sampleModel>> response)
            {
                          List<sampleModel> resp=response.body();

                          basicSimpleAdapter simpleAdapter=new basicSimpleAdapter(MainActivity.this,R.layout.single_item,resp);
                          binding.listviewId.setAdapter(simpleAdapter);

            }

            @Override
            public void onFailure(Call<List<sampleModel>> call, Throwable t) {

            }
        });



    }
}