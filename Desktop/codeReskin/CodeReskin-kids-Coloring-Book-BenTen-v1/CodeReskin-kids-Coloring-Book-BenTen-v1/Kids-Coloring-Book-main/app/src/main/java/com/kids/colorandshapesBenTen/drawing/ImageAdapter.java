package com.kids.colorandshapesBenTen.drawing;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;

import com.kids.colorandshapesBenTen.MainActivity;
import com.kids.colorandshapesBenTen.R;
import com.kids.colorandshapesBenTen.constants.MyConstant;
import com.squareup.picasso.Picasso;

public class ImageAdapter extends RecyclerView.Adapter<ImageAdapter.ImageViewHolder> {
    private Context mContext;
    OnItemClickListener onItemClickListener;
    OnItemLongClickListener onItemLongClickListener;

    public interface OnItemClickListener {
        void onItemClick(int i);
    }

    public interface OnItemLongClickListener {
        void onItemLongClick(int i);
    }

    public ImageAdapter(Context context) {
        this.mContext = context;
    }

    public ImageViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = (MyConstant.widthInPixels / 2) - (MyConstant.widthInPixels / 40);
        int i3 = (i2 * 3) / 2;
        View inflate = LayoutInflater.from(this.mContext).inflate(R.layout.grid_layout_view, (ViewGroup) null);
        RecyclerView.LayoutParams layoutParams = new RecyclerView.LayoutParams(i2, i3);
        layoutParams.setMargins(MyConstant.widthInPixels / 80, 0, 0, i3 / 30);
        inflate.setLayoutParams(layoutParams);
        return new ImageViewHolder(inflate);
    }

    public void onBindViewHolder(ImageViewHolder imageViewHolder, final int i) {
        if (MainActivity.isBuy.booleanValue()) {
            imageViewHolder.lock.setVisibility(4);
        } else if (i < 14) {
            imageViewHolder.lock.setVisibility(4);
        } else {
            imageViewHolder.lock.setVisibility(0);
        }
        imageViewHolder.imageViewInside.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageViewHolder.imageView.setBackgroundColor(-1);
        Picasso.get().load(MyConstant.bitmapIds[i].intValue()).into(imageViewHolder.imageViewInside);
        imageViewHolder.imageView.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                ImageAdapter.this.animateClick(view);
                ImageAdapter.this.onItemClick(i);
            }
        });
        imageViewHolder.imageView.setOnLongClickListener(new View.OnLongClickListener() {
            public boolean onLongClick(View view) {
                ImageAdapter.this.onItemLongClick(i);
                return true;
            }
        });
    }

    public int getItemCount() {
        return MyConstant.bitmapIds.length;
    }

    class ImageViewHolder extends RecyclerView.ViewHolder {
        FrameLayout imageView;
        ImageView imageViewInside;
        ImageView lock;

        public ImageViewHolder(View view) {
            super(view);
            this.imageView = (FrameLayout) view.findViewById(R.id.imageView);
            this.imageViewInside = (ImageView) view.findViewById(R.id.imageViewInside);
            this.lock = (ImageView) view.findViewById(R.id.lock);
        }
    }

    /* access modifiers changed from: private */
    public void animateClick(View view) {
        view.startAnimation(AnimationUtils.loadAnimation(this.mContext, R.anim.pop_in_low));
    }

    public void setOnItemClickListener(OnItemClickListener onItemClickListener2) {
        this.onItemClickListener = onItemClickListener2;
    }

    public void onItemClick(int i) {
        OnItemClickListener onItemClickListener2 = this.onItemClickListener;
        if (onItemClickListener2 != null) {
            onItemClickListener2.onItemClick(i);
        }
    }

    public void setOnItemLongClickListener(OnItemLongClickListener onItemLongClickListener2) {
        this.onItemLongClickListener = onItemLongClickListener2;
    }

    public void onItemLongClick(int i) {
        OnItemLongClickListener onItemLongClickListener2 = this.onItemLongClickListener;
        if (onItemLongClickListener2 != null) {
            onItemLongClickListener2.onItemLongClick(i);
        }
    }
}
