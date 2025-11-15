package com.musictechnology.gaana;

import android.media.MediaPlayer;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

public class MusicFragment extends Fragment {

    ImageView ivSongBanner;
    TextView tvSongName,tvStartTime,tvTotalTime;
    SeekBar sbSongSeekBar;
    ImageView ivPreviousSong,ivNextSong,ivBackSkipSong,ivForwordSkipSong,ivPlaySong,ivPauseSong,ivShareSong,ivLikeSong,ivDownloadSong;
    private int currentIndex = 0;
    MediaPlayer mediaPlayer;

    private static int sTime=0,tTime=0,oTime=0,bTime=10000,fTime=10000;

    Handler h=new Handler();



    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_music, container, false);

        //find id
        ivSongBanner=view.findViewById(R.id.ivMusicBannerMusic);
        tvSongName=view.findViewById(R.id.tvMusicNameMusic);
        tvStartTime=view.findViewById(R.id.tvMusicStartTime);
        tvTotalTime=view.findViewById(R.id.tvMusicTotalTime);
        sbSongSeekBar=view.findViewById(R.id.sbMusicToatl);
        ivPreviousSong=view.findViewById(R.id.ivMusicPreviousSong);
        ivNextSong=view.findViewById(R.id.ivMusicNextSong);
        ivBackSkipSong=view.findViewById(R.id.ivMusicBackSkipSong);
        ivForwordSkipSong=view.findViewById(R.id.ivMusicForwordSkipSong);
        ivPlaySong=view.findViewById(R.id.ivMusicPlaySong);
        ivShareSong=view.findViewById(R.id.ivMusicShareSong);
        ivLikeSong=view.findViewById(R.id.ivMusicLikeSong);
        ivDownloadSong=view.findViewById(R.id.ivMusicDownloadSong);

        ArrayList<Integer> songArrayList = new ArrayList<>();
        songArrayList.add(0,R.raw.mera_yaar_song);
        songArrayList.add(1,R.raw.tum_takk_song);
        songArrayList.add(2,R.raw.suniyan_suniyan_song);
        songArrayList.add(3,R.raw.saiyann_song);
        songArrayList.add(4,R.raw.tum_jo_aaye_song);
        songArrayList.add(5,R.raw.dagabaaz_re_song);
        songArrayList.add(6,R.raw.mast_magan_song);
        songArrayList.add(7,R.raw.lutt_putt_gya_song);

        mediaPlayer=MediaPlayer.create(getActivity(),songArrayList.get(currentIndex));

        ivPlaySong.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(mediaPlayer!=null && mediaPlayer.isPlaying()){

                    mediaPlayer.pause();
                    ivPlaySong.setImageResource(R.drawable.icon_play);
                }
                else
                {
                    mediaPlayer.start();
                    ivPlaySong.setImageResource(R.drawable.icon_pause);
                }

                tTime=mediaPlayer.getDuration();  //total time
                sTime=mediaPlayer.getCurrentPosition();  //current time of media

                if(oTime == 0)
                {
                    sbSongSeekBar.setMax(tTime);
                    oTime=1;
                }

                //35000 = 350 5 min 50 sec

                tvTotalTime.setText(String.format("%d:%d",
                        TimeUnit.MILLISECONDS.toMinutes(tTime),
                        TimeUnit.MILLISECONDS.toSeconds(tTime)-
                        TimeUnit.MINUTES.toSeconds(TimeUnit.MILLISECONDS.toMinutes(tTime ))));

                tvStartTime.setText(String.format("%d:%d",
                        TimeUnit.MILLISECONDS.toMinutes(sTime),
                        TimeUnit.MILLISECONDS.toSeconds(sTime)-
                        TimeUnit.MINUTES.toSeconds((TimeUnit.MILLISECONDS.toMinutes(sTime)))));

                h.postDelayed(UpdateSongProgress,1000);

                songDetails();


            }


        });

        sbSongSeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {

                if(fromUser)
                {
                    mediaPlayer.seekTo(progress);
                    sbSongSeekBar.setProgress(progress);
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });

        ivPreviousSong.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if(currentIndex > 0)
                {
                    currentIndex--;
                }
                else
                {
                    currentIndex=songArrayList.size()-1;
                }

                if(mediaPlayer.isPlaying())
                {
                    mediaPlayer.stop();
                }

                if(mediaPlayer!=null)
                {
                    ivPlaySong.setImageResource(R.drawable.icon_pause);
                }

                mediaPlayer=MediaPlayer.create(getActivity(),songArrayList.get(currentIndex));

                tTime=mediaPlayer.getDuration();  //total time
                sTime=mediaPlayer.getCurrentPosition();  //current time of media
                oTime=0;
                if(oTime == 0)
                {
                    sbSongSeekBar.setMax(tTime);
                    oTime=1;
                }

                //35000 = 350 5 min 50 sec

                tvTotalTime.setText(String.format("%d:%d",
                        TimeUnit.MILLISECONDS.toMinutes(tTime),
                        TimeUnit.MILLISECONDS.toSeconds(tTime)-
                                TimeUnit.MINUTES.toSeconds(TimeUnit.MILLISECONDS.toMinutes(tTime ))));

                tvStartTime.setText(String.format("%d:%d",
                        TimeUnit.MILLISECONDS.toMinutes(sTime),
                        TimeUnit.MILLISECONDS.toSeconds(sTime)-
                                TimeUnit.MINUTES.toSeconds((TimeUnit.MILLISECONDS.toMinutes(sTime)))));

                h.postDelayed(UpdateSongProgress,1000);

                songDetails();


                mediaPlayer.start();
                songDetails();


            }
        });

        ivBackSkipSong.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if((sTime-bTime) > 0)
                {
                    sTime=sTime-bTime;
                    mediaPlayer.seekTo(sTime);
                }
                else
                {
                    Toast.makeText(getActivity(),"Cannot Jump Backword for 10 sec",Toast.LENGTH_SHORT).show();
                }
            }
        });

        ivForwordSkipSong.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if((sTime+bTime) < tTime)
                {
                    sTime=sTime+bTime;
                    mediaPlayer.seekTo(sTime);
                }
                else
                {
                    Toast.makeText(getActivity(),"Cannot Jump Forword for 10 sec",Toast.LENGTH_SHORT).show();
                }
            }
        });

        ivNextSong.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if(currentIndex < songArrayList.size()-1)
                {
                    currentIndex++;
                }
                else
                {
                    currentIndex=0;
                }

                if(mediaPlayer.isPlaying())
                {
                    mediaPlayer.stop();
                }

                if(mediaPlayer!=null)
                {
                    ivPlaySong.setImageResource(R.drawable.icon_pause);
                }

                mediaPlayer=MediaPlayer.create(getActivity(),songArrayList.get(currentIndex));

                tTime=mediaPlayer.getDuration();  //total time
                sTime=mediaPlayer.getCurrentPosition();  //current time of media
                oTime=0;
                if(oTime == 0)
                {
                    sbSongSeekBar.setMax(tTime);
                    oTime=1;
                }

                //35000 = 350 5 min 50 sec

                tvTotalTime.setText(String.format("%d:%d",
                        TimeUnit.MILLISECONDS.toMinutes(tTime),
                        TimeUnit.MILLISECONDS.toSeconds(tTime)-
                                TimeUnit.MINUTES.toSeconds(TimeUnit.MILLISECONDS.toMinutes(tTime ))));

                tvStartTime.setText(String.format("%d:%d",
                        TimeUnit.MILLISECONDS.toMinutes(sTime),
                        TimeUnit.MILLISECONDS.toSeconds(sTime)-
                                TimeUnit.MINUTES.toSeconds((TimeUnit.MILLISECONDS.toMinutes(sTime)))));

                h.postDelayed(UpdateSongProgress,1000);

                songDetails();


                mediaPlayer.start();
                songDetails();


            }
        });


        ivLikeSong.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if(ivLikeSong == null){


                    ivLikeSong.setImageResource(R.drawable.icon_beforefavorite);
                }
                else
                {

                    ivLikeSong.setImageResource(R.drawable.icon_favorite);
                }
            }
        });


        return view;
    }

    private void songDetails() {

        if(currentIndex == 0)
        {
            tvSongName.setText("Mera Yaar From('Bhaag Milka Bhaag')");
            ivSongBanner.setImageResource(R.drawable.mera_yarr_song_banner);
        } else if (currentIndex == 1) {

            tvSongName.setText("Tum Takk From('Raanjhanna')");
            ivSongBanner.setImageResource(R.drawable.tum_takk_song_banner);

        }else if (currentIndex == 2) {

            tvSongName.setText("Suniyan Suniyan Juss x MixSingh')");
            ivSongBanner.setImageResource(R.drawable.suniyann_suniyann_song_banner);
        }else if (currentIndex == 3) {

            tvSongName.setText("Saiyyan By('Kailash Kher')");
            ivSongBanner.setImageResource(R.drawable.saiyann_song_banner);
        }else if (currentIndex == 4) {

            tvSongName.setText("Tum Jo Aaye('Once Upon A Time In Mumbai')");
            ivSongBanner.setImageResource(R.drawable.tum_jo_aaye_song_banner);
        }else if (currentIndex == 5) {

            tvSongName.setText("Dagabaaz Re ('')");
            ivSongBanner.setImageResource(R.drawable.dagabaaz_re_song_banner);
        }else if (currentIndex == 6) {

            tvSongName.setText("Mast Magan ('')");
            ivSongBanner.setImageResource(R.drawable.mast_magan_song_banner);
        }else if (currentIndex == 7) {

            tvSongName.setText("Lutt Putt Gya ('')");
            ivSongBanner.setImageResource(R.drawable.lutt_putt_gya_song_banner);
        }


    }

    private Runnable UpdateSongProgress = new Runnable() {
        @Override
        public void run() {
            sTime=mediaPlayer.getCurrentPosition();

            tvStartTime.setText(String.format("%d:%d",
                    TimeUnit.MILLISECONDS.toMinutes(sTime),
                    TimeUnit.MILLISECONDS.toSeconds(sTime)-
                            TimeUnit.MINUTES.toSeconds((TimeUnit.MILLISECONDS.toMinutes(sTime)))));

            sbSongSeekBar.setProgress(sTime);

            h.postDelayed(this,1000);
        }
    };




}