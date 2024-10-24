package com.kids.colorandshapesBenTen.media;

import android.content.Context;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.media.PlaybackParams;
import android.os.Build;
import android.util.Log;
import com.google.firebase.messaging.Constants;
import com.kids.colorandshapesBenTen.R;

import java.util.Random;

public class MyMediaPlayer {
    private String colorSoundString;
    Context context;
    /* access modifiers changed from: private */
    public int length = 0;
    AudioManager manager;
    MediaPlayer mp = null;

    public MyMediaPlayer(Context context2) {
        this.context = context2;
        this.manager = (AudioManager) context2.getSystemService("audio");
    }

    public void playSound(int i) {
        MediaPlayer create = MediaPlayer.create(this.context, i);
        this.mp = create;
        if (create != null) {
            try {
                if (Build.VERSION.SDK_INT >= 23) {
                    PlaybackParams playbackParams = new PlaybackParams();
                    playbackParams.setPitch(1.18f);
                    this.mp.setPlaybackParams(playbackParams);
                }
                this.mp.seekTo(this.length);
                this.mp.start();
                this.mp.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                    public void onCompletion(MediaPlayer mediaPlayer) {
                        mediaPlayer.stop();
                        mediaPlayer.reset();
                        mediaPlayer.release();
                        int unused = MyMediaPlayer.this.length = 0;
                    }
                });
            } catch (Exception e) {
                Log.d(Constants.IPC_BUNDLE_KEY_SEND_ERROR, e.toString());
            }
        }
    }

    public void StopMp() {
        MediaPlayer mediaPlayer = this.mp;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.stop();
                this.mp.reset();
                this.mp.release();
                this.mp = null;
                this.length = 0;
            } catch (Exception e) {
                Log.d(Constants.IPC_BUNDLE_KEY_SEND_ERROR, e.toString());
            }
        }
    }

    public void StopMp(MediaPlayer mediaPlayer) {
        if (mediaPlayer != null) {
            try {
                mediaPlayer.stop();
                mediaPlayer.reset();
                mediaPlayer.release();
                this.length = 0;
            } catch (Exception e) {
                Log.d(Constants.IPC_BUNDLE_KEY_SEND_ERROR, e.toString());
            }
        }
    }

    public void speakApplause() {
        int identifier = this.context.getResources().getIdentifier(getRandomApplause().toLowerCase(), "raw", this.context.getPackageName());
        if (identifier != 0) {
            playSound(identifier);
        }
    }

    private String getRandomApplause() {
        int nextInt = new Random().nextInt(4) + 1;
        if (nextInt == 1) {
            return "applause_excellent";
        }
        if (nextInt == 2) {
            return "applause_greatjob";
        }
        if (nextInt == 3) {
            return "applause_intelligent";
        }
        if (nextInt != 4) {
            return nextInt != 5 ? "applause_excellent" : "applause_youdid";
        }
        return "applause_terrific";
    }

    public String getRandomFishSound() {
        int nextInt = new Random().nextInt(2) + 1;
        return (nextInt == 1 || nextInt != 2) ? "fishsound1" : "fishsound2";
    }

    public void playFishRandomSound() {
        int identifier = this.context.getResources().getIdentifier(getRandomFishSound().toLowerCase(), "raw", this.context.getPackageName());
        if (identifier != 0) {
            playSound(identifier);
        }
    }

    public String getRandomMonsterSound() {
        int nextInt = new Random().nextInt(3) + 1;
        if (nextInt != 1) {
            return nextInt != 2 ? "monstertouch3" : "monstertouch2";
        }
        return "monstertouch1";
    }

    public void playMonsterRandomSound() {
        int identifier = this.context.getResources().getIdentifier(getRandomMonsterSound().toLowerCase(), "raw", this.context.getPackageName());
        if (identifier != 0) {
            playSound(identifier);
        }
    }

    public String getRandomColorSound() {
        switch (new Random().nextInt(9) + 1) {
            case 1:
                this.colorSoundString = "colortouch1";
                break;
            case 2:
                this.colorSoundString = "colortouch2";
                break;
            case 3:
                this.colorSoundString = "colortouch3";
                break;
            case 4:
                this.colorSoundString = "colortouch4";
                break;
            case 5:
                this.colorSoundString = "colortouch5";
                break;
            case 6:
                this.colorSoundString = "colortouch6";
                break;
            case 7:
                this.colorSoundString = "colortouch7";
                break;
            case 8:
                this.colorSoundString = "colortouch8";
                break;
            case 9:
                this.colorSoundString = "colortouch9";
                break;
            case 10:
                this.colorSoundString = "colortouch10";
                break;
            default:
                this.colorSoundString = "colortouch1";
                break;
        }
        return this.colorSoundString;
    }

    public void playColorRandomSound() {
        int identifier = this.context.getResources().getIdentifier(getRandomColorSound().toLowerCase(), "raw", this.context.getPackageName());
        if (identifier != 0) {
            playSound(identifier);
        }
    }

    public void playClickSound() {
        StopMp();
        playSound(R.raw.click);
    }

    public String getRandomSelectArtSound() {
        switch (new Random().nextInt(7) + 1) {
            case 1:
                return "art1";
            case 2:
                return "art2";
            case 4:
                return "art4";
            case 5:
                return "art5";
            case 6:
                return "art6";
            case 7:
                return "art7";
            case 8:
                return "art8";
            default:
                return "art3";
        }
    }

    public void playSelectArtRandomSound() {
        int identifier = this.context.getResources().getIdentifier(getRandomSelectArtSound().toLowerCase(), "raw", this.context.getPackageName());
        if (identifier != 0) {
            playSound(identifier);
        }
    }
}
