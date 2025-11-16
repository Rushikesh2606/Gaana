package com.musictechnology.gaana;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.MultiAutoCompleteTextView;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;

public class SearchFragment extends Fragment {

    MultiAutoCompleteTextView search;
    RecyclerView recyclerSongs;
    ArrayList<SongsModel> allSongs = new ArrayList<>();
    ArrayList<SongsModel> filteredSongs = new ArrayList<>();

    SongAdapter adapter;
    HashMap<String, Integer> songImages = new HashMap<>();

    private void setupImageMap() {
        songImages.put("dagabaaz_re_song", R.drawable.dagabaaz_re_song_banner);
        songImages.put("mera_yaar_song", R.drawable.mera_yarr_song_banner);
        songImages.put("lutt_putt_gya_song", R.drawable.lutt_putt_gya_song_banner);
        songImages.put("mast_magan_song", R.drawable.mast_magan_song_banner);
        songImages.put("suniyan_suniyan_song", R.drawable.suniyann_suniyann_song_banner);
        songImages.put("saiyann_song", R.drawable.saiyann_song_banner);
        songImages.put("tum_takk_song", R.drawable.tum_takk_song_banner);
        songImages.put("tum_jo_aaye_song", R.drawable.tum_jo_aaye_song_banner);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_search, container, false);

        search = view.findViewById(R.id.search);
        recyclerSongs = view.findViewById(R.id.recycle);

        loadSongsFromRaw();

        adapter = new SongAdapter(getContext(), allSongs);
        recyclerSongs.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerSongs.setAdapter(adapter);

        // Setup AutoComplete
        search.setThreshold(1);
        search.setTokenizer(new MultiAutoCompleteTextView.CommaTokenizer());

        search.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterSongs(s.toString());
            }

            @Override public void afterTextChanged(Editable s) {}
        });

        return view;
    }

    private void loadSongsFromRaw() {

        setupImageMap(); // load image mapping

        Field[] fields = R.raw.class.getFields();

        for (Field field : fields) {

            String rawName = field.getName();  // actual raw file name
            String finalName = capitalize(rawName.replace("_", " "));

            int imageRes;

            // If a matching image exists
            if (songImages.containsKey(rawName)) {
                imageRes = songImages.get(rawName);
            }
            else {
                imageRes = R.drawable.musiclogo; // default image
            }

            allSongs.add(new SongsModel(finalName, imageRes));
        }
    }


    private void filterSongs(String text) {
        filteredSongs.clear();

        if (text.isEmpty()) {
            adapter.updateList(allSongs);
            return;
        }

        for (SongsModel song : allSongs) {
            if (song.getName().toLowerCase().contains(text.toLowerCase())) {
                filteredSongs.add(song);
            }
        }

        adapter.updateList(filteredSongs);
    }

    private String capitalize(String str) {
        String[] arr = str.split(" ");
        StringBuilder sb = new StringBuilder();

        for (String word : arr) {
            sb.append(Character.toUpperCase(word.charAt(0)))
                    .append(word.substring(1))
                    .append(" ");
        }

        return sb.toString().trim();
    }
}
