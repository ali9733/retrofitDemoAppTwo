package com.example.retrofitdemoapptwo;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;

public interface retrofitApi
{
   @GET("users/")
   Call<List<sampleModel>> getAllDatas();
}
