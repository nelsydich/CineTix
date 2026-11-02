package com.kelompok.cinetix;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public class MoviesDetailsFragment extends Fragment {

    public MoviesDetailsFragment() {
        // Required empty public constructor
    }


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_movies_details, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        Bundle bundle = getArguments();

        String producer = bundle.getString("movie_producer");
        String director = bundle.getString("movie_director");
        String writers = bundle.getString("movie_writers");
        String production = bundle.getString("movie_production");
        String synopsis = bundle.getString("movie_synopsis");


        TextView tvSynopsis = view.findViewById(R.id.tv_movies_details_synopsis);
        TextView tvProducer = view.findViewById(R.id.tv_movies_details_producer);
        TextView tvDirector = view.findViewById(R.id.tv_movies_details_director);
        TextView tvWriters = view.findViewById(R.id.tv_movies_details_writers);
        TextView tvProduction = view.findViewById(R.id.tv_movies_details_production);

        tvSynopsis.setText(synopsis);
        tvProducer.setText(producer);
        tvDirector.setText(director);
        tvWriters.setText(writers);
        tvProduction.setText(production);
    }

}