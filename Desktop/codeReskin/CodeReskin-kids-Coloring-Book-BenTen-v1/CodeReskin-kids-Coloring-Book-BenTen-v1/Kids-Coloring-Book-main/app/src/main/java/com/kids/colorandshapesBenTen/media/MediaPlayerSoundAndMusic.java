package com.kids.colorandshapesBenTen.media;

import android.content.Context;
import android.media.MediaPlayer;
import com.kids.colorandshapesBenTen.constants.MyConstant;

public class MediaPlayerSoundAndMusic {
    private Context context;
    private MediaPlayer mPlayer1;

    public void instializeMusic(Context context2, int i) {
        this.context = context2;
        try {
            MediaPlayer create = MediaPlayer.create(context2, i);
            this.mPlayer1 = create;
            create.setLooping(true);
            this.mPlayer1.setAudioStreamType(3);
        } catch (Exception unused) {
        }
    }

    public void startMainMusic() {
        MediaPlayer mediaPlayer = this.mPlayer1;
//        if (mediaPlayer != null && !mediaPlayer.isPlaying() && !MyConstant.mute) {
            this.mPlayer1.start();
//        }
    }

    public void pauseMainMusic() {
        MediaPlayer mediaPlayer = this.mPlayer1;
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            this.mPlayer1.pause();
        }
    }

    public void destroyMusic() {
        this.mPlayer1.release();
    }
}
