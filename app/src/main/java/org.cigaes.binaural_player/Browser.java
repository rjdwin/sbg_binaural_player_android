/*
 * Binaural player
 * © Nicolas George -- 2010
 * SBG file picker
 *
 * This program is free software; you can redistribute it and/or modify it
 * under the terms of the GNU General Public License as published by the
 * Free Software Foundation; version 2 of the License.
 */

package org.cigaes.binaural_player;

import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class Browser extends LinearLayout implements View.OnClickListener
{
    File_click_listener callback;

    public Browser(Context context)
    {
        super(context);
        setOrientation(VERTICAL);

        TextView description = new TextView(context);
        description.setText("Choose an .sbg sequence file to play.");
        addView(description);

        Button open_button = new Button(context);
        open_button.setText("Open SBG file");
        open_button.setOnClickListener(this);
        addView(open_button);
    }

    public void set_file_click_listener(File_click_listener listener)
    {
        callback = listener;
    }

    @Override
    public void onClick(View view)
    {
        if (callback != null)
            callback.on_browser_open();
    }

    public interface File_click_listener
    {
        void on_browser_open();
    }
}
