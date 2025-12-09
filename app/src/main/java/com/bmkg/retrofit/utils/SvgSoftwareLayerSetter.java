package com.bmkg.retrofit.utils;

import android.graphics.drawable.PictureDrawable;
import android.view.View;
import android.widget.ImageView;

import com.bumptech.glide.request.target.ImageViewTarget;

public class SvgSoftwareLayerSetter extends ImageViewTarget<PictureDrawable> {

    public SvgSoftwareLayerSetter(View view) {
        super((ImageView) view);
    }

    @Override
    protected void setResource(PictureDrawable resource) {
        view.setLayerType(View.LAYER_TYPE_SOFTWARE, null);
        ((ImageView) view).setImageDrawable(resource);
    }
}
