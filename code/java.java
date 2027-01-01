package com.maxplugins.sample;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ContentValues;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteStatement;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.PowerManager;
import android.os.SystemClock;
import android.text.Editable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.CharacterStyle;
import android.text.style.ForegroundColorSpan;
import android.util.Base64;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.HapticFeedbackConstants;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.collection.LongSparseArray;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.text.TextPaint;

import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;

import org.json.JSONArray;
import org.json.JSONObject;

import org.telegram.messenger.AccountInstance;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.BaseController;
import org.telegram.messenger.BotInlineKeyboard;
import org.telegram.messenger.ChatObject;
import org.telegram.messenger.ContactsController;
import org.telegram.messenger.FileLoader;
import org.telegram.messenger.FlagSecureReason;
import org.telegram.messenger.ImageLocation;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.NotificationsController;
import org.telegram.messenger.SendMessagesHelper;
import org.telegram.messenger.UserConfig;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.ActionBar.ActionBarMenu;
import org.telegram.ui.ActionBar.ActionBarMenuItem;
import org.telegram.ui.ActionBar.ActionBarMenuSubItem;
import org.telegram.ui.ActionBar.BackDrawable;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.ChatMessageCell;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.AnimatedEmojiDrawable;
import org.telegram.ui.Components.AnimatedEmojiSpan;
import org.telegram.ui.Components.BackupImageView;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.ChatAvatarContainer;
import org.telegram.ui.Components.ColorPicker;
import org.telegram.ui.Components.ColoredImageSpan;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.PopupSwipeBackLayout;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.SizeNotifierFrameLayout;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretVoicePlayer;
import org.telegram.ui.SettingsActivity;

public class Main {

    // ==================== Material Design 3 (M3 / Material You) ====================

    public static class M3Palette {
        public final boolean dark;
        public final int surface;
        public final int surfaceContainerLow;
        public final int surfaceContainer;
        public final int surfaceContainerHigh;
        public final int surfaceContainerHighest;

        public final int primary;
        public final int onPrimary;
        public final int primaryContainer;
        public final int onPrimaryContainer;

        public final int secondaryContainer;
        public final int onSecondaryContainer;

        public final int onSurface;
        public final int onSurfaceVariant;
        public final int outline;
        public final int outlineVariant;

        public final int error;
        public final int errorContainer;
        public final int onErrorContainer;

        private static int getSysColor(Context ctx, String name, int fallback) {
            if (ctx != null && Build.VERSION.SDK_INT >= 31) {
                try {
                    int id = ctx.getResources().getIdentifier(name, "color", "android");
                    if (id != 0) {
                        return ctx.getColor(id);
                    }
                } catch (Throwable ignored) {}
            }
            return fallback;
        }

        private static int blend(int color1, int color2, float ratio) {
            float inv = 1.0f - ratio;
            int r = (int) (Color.red(color1) * inv + Color.red(color2) * ratio);
            int g = (int) (Color.green(color1) * inv + Color.green(color2) * ratio);
            int b = (int) (Color.blue(color1) * inv + Color.blue(color2) * ratio);
            return Color.rgb(Math.min(255, Math.max(0, r)), Math.min(255, Math.max(0, g)), Math.min(255, Math.max(0, b)));
        }

        public static M3Palette resolve(Context ctx) {
            boolean isDark = false;
            try {
                isDark = Theme.isCurrentThemeDark();
            } catch (Throwable ignored) {}
            return new M3Palette(ctx, isDark);
        }

        private M3Palette(Context ctx, boolean isDark) {
            this.dark = isDark;
            if (isDark) {
                int n900 = getSysColor(ctx, "system_neutral1_900", 0xFF191C20);
                int n800 = getSysColor(ctx, "system_neutral1_800", 0xFF2E3135);
                int n1000 = getSysColor(ctx, "system_neutral1_1000", 0xFF0C0E12);
                int n100 = getSysColor(ctx, "system_neutral1_100", 0xFFE2E2E9);
                int nv200 = getSysColor(ctx, "system_neutral2_200", 0xFFC4C6D0);
                int nv400 = getSysColor(ctx, "system_neutral2_400", 0xFF8E9099);
                int nv700 = getSysColor(ctx, "system_neutral2_700", 0xFF44474F);

                this.surface = blend(n900, n1000, 0.55f);
                this.surfaceContainerLow = blend(n900, n1000, 0.25f);
                this.surfaceContainer = n900;
                this.surfaceContainerHigh = blend(n900, n800, 0.45f);
                this.surfaceContainerHighest = blend(n900, n800, 0.85f);

                this.primary = getSysColor(ctx, "system_accent1_200", 0xFFB0C6FF);
                this.onPrimary = getSysColor(ctx, "system_accent1_800", 0xFF002D6E);
                this.primaryContainer = getSysColor(ctx, "system_accent1_700", 0xFF28437F);
                this.onPrimaryContainer = getSysColor(ctx, "system_accent1_100", 0xFFD9E2FF);

                this.secondaryContainer = getSysColor(ctx, "system_accent2_700", 0xFF3E4759);
                this.onSecondaryContainer = getSysColor(ctx, "system_accent2_100", 0xFFDAE2F9);

                this.onSurface = n100;
                this.onSurfaceVariant = nv200;
                this.outline = nv400;
                this.outlineVariant = nv700;

                this.error = 0xFFFFB4AB;
                this.errorContainer = 0xFF93000A;
                this.onErrorContainer = 0xFFFFDAD6;
            } else {
                int n10 = getSysColor(ctx, "system_neutral1_10", 0xFFFBFBFF);
                int n50 = getSysColor(ctx, "system_neutral1_50", 0xFFF0F1F8);
                int n100 = getSysColor(ctx, "system_neutral1_100", 0xFFE3E5EE);
                int n900 = getSysColor(ctx, "system_neutral1_900", 0xFF1A1B20);
                int nv700 = getSysColor(ctx, "system_neutral2_700", 0xFF45464F);
                int nv500 = getSysColor(ctx, "system_neutral2_500", 0xFF757780);
                int nv200 = getSysColor(ctx, "system_neutral2_200", 0xFFC5C6D0);

                this.surface = blend(n10, n50, 0.25f);
                this.surfaceContainerLow = blend(n10, n50, 0.55f);
                this.surfaceContainer = n50;
                this.surfaceContainerHigh = blend(n50, n100, 0.50f);
                this.surfaceContainerHighest = n100;

                this.primary = getSysColor(ctx, "system_accent1_600", 0xFF3E5AA9);
                this.onPrimary = 0xFFFDFDFF;
                this.primaryContainer = getSysColor(ctx, "system_accent1_100", 0xFFD9E2FF);
                this.onPrimaryContainer = getSysColor(ctx, "system_accent1_900", 0xFF001945);

                this.secondaryContainer = getSysColor(ctx, "system_accent2_100", 0xFFDAE2F9);
                this.onSecondaryContainer = getSysColor(ctx, "system_accent2_900", 0xFF131C2B);

                this.onSurface = n900;
                this.onSurfaceVariant = nv700;
                this.outline = nv500;
                this.outlineVariant = nv200;

                this.error = 0xFFBA1A1A;
                this.errorContainer = 0xFFFFDAD6;
                this.onErrorContainer = 0xFF410002;
            }
        }
    }

    public static Drawable createM3Ripple(int bgColor, int rippleColor, float topRadiusDp, float bottomRadiusDp, int strokeColor) {
        float tR = AndroidUtilities.dp(topRadiusDp);
        float bR = AndroidUtilities.dp(bottomRadiusDp);
        float[] radii = new float[] { tR, tR, tR, tR, bR, bR, bR, bR };

        GradientDrawable content = new GradientDrawable();
        content.setColor(bgColor);
        content.setCornerRadii(radii);
        if (strokeColor != 0) {
            content.setStroke(AndroidUtilities.dp(1), strokeColor);
        }

        GradientDrawable mask = new GradientDrawable();
        mask.setColor(0xFFFFFFFF);
        mask.setCornerRadii(radii);

        return new RippleDrawable(ColorStateList.valueOf(rippleColor), content, mask);
    }

    public static GradientDrawable createM3Shape(int bgColor, float topRadiusDp, float bottomRadiusDp, int strokeColor) {
        float tR = AndroidUtilities.dp(topRadiusDp);
        float bR = AndroidUtilities.dp(bottomRadiusDp);
        GradientDrawable gd = new GradientDrawable();
        gd.setColor(bgColor);
        gd.setCornerRadii(new float[] { tR, tR, tR, tR, bR, bR, bR, bR });
        if (strokeColor != 0) {
            gd.setStroke(AndroidUtilities.dp(1), strokeColor);
        }
        return gd;
    }

    public static void styleActionBarM3(ActionBar ab, M3Palette pal) {
        if (ab == null || pal == null) return;
        try {
            ab.setBackgroundColor(pal.surface);
            ab.setTitleColor(pal.onSurface);
            ab.setSubtitleColor(pal.onSurfaceVariant);
            ab.setItemsColor(pal.onSurface, false);
            ab.setItemsBackgroundColor(pal.surfaceContainerHigh, false);
            ab.setCastShadows(false);
        } catch (Throwable ignored) {}
    }

    public static int getNavBarInset(Context ctx) {
        try {
            if (AndroidUtilities.navigationBarHeight > 0) {
                return AndroidUtilities.navigationBarHeight;
            }
        } catch (Throwable ignored) {}
        if (ctx != null) {
            try {
                int id = ctx.getResources().getIdentifier("navigation_bar_height", "dimen", "android");
                if (id > 0) {
                    return ctx.getResources().getDimensionPixelSize(id);
                }
            } catch (Throwable ignored) {}
        }
        return 0;
    }

    public static void styleAlertDialogButtonsM3(org.telegram.ui.ActionBar.AlertDialog dlg, M3Palette pal, boolean destructivePositive) {
        if (dlg == null || pal == null) return;
        try {
            View pos = dlg.getButton(DialogInterface.BUTTON_POSITIVE);
            if (pos instanceof TextView) {
                ((TextView) pos).setAllCaps(false);
                ((TextView) pos).setTextColor(destructivePositive ? pal.error : pal.primary);
            }
            View neg = dlg.getButton(DialogInterface.BUTTON_NEGATIVE);
            if (neg instanceof TextView) {
                ((TextView) neg).setAllCaps(false);
                ((TextView) neg).setTextColor(pal.onSurfaceVariant);
            }
            View neu = dlg.getButton(DialogInterface.BUTTON_NEUTRAL);
            if (neu instanceof TextView) {
                ((TextView) neu).setAllCaps(false);
                ((TextView) neu).setTextColor(pal.primary);
            }
        } catch (Throwable ignored) {}
    }

    private static Thread.UncaughtExceptionHandler origCrashHandler = null;
    private static Thread.UncaughtExceptionHandler installedCrashHandler = null;

    public static void installCrashTracer() {
        try {
            if (installedCrashHandler != null) return;
            final Thread.UncaughtExceptionHandler orig = Thread.getDefaultUncaughtExceptionHandler();
            origCrashHandler = orig;
            Thread.UncaughtExceptionHandler handler = new Thread.UncaughtExceptionHandler() {
                @Override
                public void uncaughtException(Thread t, Throwable e) {
                    try {
                        java.io.StringWriter sw = new java.io.StringWriter();
                        java.io.PrintWriter pw = new java.io.PrintWriter(sw);
                        e.printStackTrace(pw);
                        String stack = sw.toString();
                        Log.e("ExteraMax", "FATAL CRASH: " + stack);

                        File dir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
                        if (dir != null) {
                            if (!dir.exists()) dir.mkdirs();
                            File out = new File(dir, "exteramax_crash.txt");
                            FileOutputStream fos = new FileOutputStream(out);
                            fos.write(stack.getBytes("UTF-8"));
                            fos.close();
                        }
                        if (ApplicationLoader.applicationContext != null) {
                            File out2 = new File(ApplicationLoader.applicationContext.getFilesDir(), "exteramax_crash.txt");
                            FileOutputStream fos2 = new FileOutputStream(out2);
                            fos2.write(stack.getBytes("UTF-8"));
                            fos2.close();
                        }
                    } catch (Throwable ignored) {}
                    if (orig != null) {
                        orig.uncaughtException(t, e);
                    }
                }
            };
            installedCrashHandler = handler;
            Thread.setDefaultUncaughtExceptionHandler(handler);
        } catch (Throwable ignored) {}
    }


    private static final int DEL_PAGE_SIZE = 5000;

    private static Handler H = null;

    private static final String PREFS = "exteramax_prefs";

    private static final String TAG = "ExteraMax";

    public static final ConcurrentHashMap<Long, Set<Integer>> deletedStore = new ConcurrentHashMap<>();

    public static final Set<Integer> pendingReadContentMids = Collections.newSetFromMap(new ConcurrentHashMap<Integer, Boolean>());

    public static boolean pyConsumePendingReadContent(int mid) {
        return pendingReadContentMids.remove(Integer.valueOf(mid));
    }

    public static void sendReadContentForMessage(long did, int mid) {
        try {
            pendingReadContentMids.add(Integer.valueOf(mid));
            int acc = UserConfig.selectedAccount;
            MessagesController mc = MessagesController.getInstance(acc);
            boolean isChannel = false;
            if (did < 0) {
                Object ch = getChatCompat(mc, -did);
                if (ch != null && chatIsChannel(ch)) {
                    isChannel = true;
                }
            }
            ArrayList<Integer> ids = new ArrayList<>(1);
            ids.add(Integer.valueOf(mid));
            if (isChannel) {
                Object req = newInst(CLS_REQ_CH_READ_CONTENTS);
                if (req != null) {
                    sf(req, "channel", getInputChannelCompat(getChatCompat(mc, -did)));
                    sf(req, "id", ids);
                    sendReqCompat(ConnectionsManager.getInstance(acc), req, null);
                }
            } else {
                Object req = newInst(CLS_REQ_MSG_READ_CONTENTS);
                if (req != null) {
                    sf(req, "id", ids);
                    sendReqCompat(ConnectionsManager.getInstance(acc), req, null);
                }
            }
        } catch (Throwable t) {
            err("sendReadContent", new Exception(t));
        }
    }

    public static long pk(long j, int i) {
        return (j << 32) ^ (i & 4294967295L);
    }

    public static Set<Integer> getDeletedIds(long did) {
        Set<Integer> set = deletedStore.get(Long.valueOf(did));
        if (set == null) {
            set = ConcurrentHashMap.newKeySet();
            Set<Integer> existing = deletedStore.putIfAbsent(Long.valueOf(did), set);
            if (existing != null) set = existing;
        }
        return set;
    }

    public static void addDeleted(long did, Collection<Integer> mids) {
        if (did == 0 || did == 489000L || mids == null || mids.isEmpty()) return;
        Set<Integer> validMids = new HashSet<>();
        for (Integer mid : mids) {
            if (mid != null && mid.intValue() > 0) {
                validMids.add(mid);
            }
        }
        if (validMids.isEmpty()) return;
        getDeletedIds(did).addAll(validMids);
        if (db != null) {
            for (Integer mid : validMids) {
                db.rem.add(Long.valueOf(pk(did, mid.intValue())));
            }
        }
        if (hm != null) {
            hm.ensureDynamicHooks();
        }
    }

    public static void removeDeleted(long did, Collection<Integer> mids) {
        if (did == 0 || mids == null || mids.isEmpty()) return;
        Set<Integer> set = deletedStore.get(Long.valueOf(did));
        if (set != null) {
            set.removeAll(mids);
        }
        if (did < -1000000000000L) {
            long chId = -did - 1000000000000L;
            Set<Integer> set2 = deletedStore.get(Long.valueOf(-chId));
            if (set2 != null) set2.removeAll(mids);
        } else if (did < 0) {
            long chId = -did;
            Set<Integer> set2 = deletedStore.get(Long.valueOf(-1000000000000L - chId));
            if (set2 != null) set2.removeAll(mids);
        }
        if (db != null) {
            db.purge(did, new ArrayList<>(mids));
            if (did < -1000000000000L) {
                long chId = -did - 1000000000000L;
                db.purge(-chId, new ArrayList<>(mids));
            } else if (did < 0) {
                long chId = -did;
                db.purge(-1000000000000L - chId, new ArrayList<>(mids));
            }
        }
    }

    public static boolean hasDeletedForDialog(long did) {
        if (did == 0 || deletedStore.isEmpty()) return false;
        Set<Integer> set = deletedStore.get(Long.valueOf(did));
        if (set != null && !set.isEmpty()) return true;
        if (did < -1000000000000L) {
            long chId = -did - 1000000000000L;
            set = deletedStore.get(Long.valueOf(-chId));
            if (set != null && !set.isEmpty()) return true;
        } else if (did < 0) {
            long chId = -did;
            set = deletedStore.get(Long.valueOf(-1000000000000L - chId));
            if (set != null && !set.isEmpty()) return true;
        }
        return false;
    }

    public static boolean isDeletedMsg(long did, int mid) {
        if (mid <= 0 || did == 0 || deletedStore.isEmpty()) return false;
        Set<Integer> set = deletedStore.get(Long.valueOf(did));
        if (set != null && set.contains(Integer.valueOf(mid))) return true;
        if (did < -1000000000000L) {
            long chId = -did - 1000000000000L;
            set = deletedStore.get(Long.valueOf(-chId));
            if (set != null && set.contains(Integer.valueOf(mid))) return true;
        } else if (did < 0) {
            long chId = -did;
            set = deletedStore.get(Long.valueOf(-1000000000000L - chId));
            if (set != null && set.contains(Integer.valueOf(mid))) return true;
        }
        return false;
    }

    public static final ConcurrentHashMap<Long, Integer> readDatesCache = new ConcurrentHashMap<>();

    public static void saveReadDate(long did, int mid, int readDate) {
        if (did == 0 || mid <= 0 || readDate <= 0) return;
        readDatesCache.put(Long.valueOf(pk(did, mid)), Integer.valueOf(readDate));
        if (db != null) {
            db.saveReadDate(did, mid, readDate);
        }
        if (did > 0) {
            presenceRecord(did, readDate);
        }
    }

    public static int getReadDate(long did, int mid) {
        if (did == 0 || mid <= 0) return 0;
        Integer cached = readDatesCache.get(Long.valueOf(pk(did, mid)));
        if (cached != null) return cached.intValue();
        if (db != null) {
            int d = db.getReadDate(did, mid);
            if (d > 0) {
                readDatesCache.put(Long.valueOf(pk(did, mid)), Integer.valueOf(d));
                return d;
            }
        }
        return 0;
    }

    public static boolean isDeletedMsg(MessageObject mo) {
        if (mo == null) return false;
        if (mo.isSending() || (mo.messageOwner != null && mo.messageOwner.send_state != 0)) return false;
        long did = mo.getDialogId();
        if (did == 0 && mo.messageOwner != null) {
            if (mo.messageOwner.dialog_id != 0) {
                did = mo.messageOwner.dialog_id;
            } else {
                try {
                    did = MessageObject.getDialogId(mo.messageOwner);
                } catch (Throwable ignored) {}
            }
        }
        return mo.deleted || isDeletedMsg(did, mo.getId());
    }

    // ==================== Feature 1: Shadowban ====================
    public static class ShadowbanEntry {
        public final long userId;
        public final boolean hideDialog;
        public final boolean hideInGroups;

        public ShadowbanEntry(long userId, boolean hideDialog, boolean hideInGroups) {
            this.userId = userId;
            this.hideDialog = hideDialog;
            this.hideInGroups = hideInGroups;
        }
    }

    public static class ShadowbanStore {
        public static final ConcurrentHashMap<Long, ShadowbanEntry> map = new ConcurrentHashMap<>();

        public static boolean isEmpty() {
            return map.isEmpty();
        }

        public static boolean hidesDialog(long did) {
            if (did <= 0) return false;
            ShadowbanEntry entry = map.get(Long.valueOf(did));
            return entry != null && entry.hideDialog;
        }

        public static boolean hidesInGroups(long fromChatId) {
            if (fromChatId <= 0) return false;
            ShadowbanEntry entry = map.get(Long.valueOf(fromChatId));
            return entry != null && entry.hideInGroups;
        }

        public static void add(long uid, boolean hideDialog, boolean hideInGroups) {
            if (uid <= 0) return;
            map.put(Long.valueOf(uid), new ShadowbanEntry(uid, hideDialog, hideInGroups));
            if (Main.db != null) {
                Main.db.saveShadowban(uid, hideDialog, hideInGroups);
            }
            if (Main.hm != null) {
                Main.hm.ensureDynamicHooks();
            }
        }

        public static void remove(long uid) {
            map.remove(Long.valueOf(uid));
            if (Main.db != null) {
                Main.db.removeShadowban(uid);
            }
        }

        public static List<ShadowbanEntry> all() {
            return new ArrayList<>(map.values());
        }
    }

    // ==================== Feature 2: Chat Exclusions ====================
    public static class DialogExclusion {
        public final long dialogId;
        public final int reading; // 0=DEFAULT, 1=ALWAYS, 2=NEVER
        public final int typing;  // 0=DEFAULT, 1=ALWAYS, 2=NEVER

        public DialogExclusion(long dialogId, int reading, int typing) {
            this.dialogId = dialogId;
            this.reading = reading;
            this.typing = typing;
        }
    }

    public static class ExclusionsStore {
        public static final ConcurrentHashMap<Long, DialogExclusion> map = new ConcurrentHashMap<>();

        public static int getMode(long did, boolean isReading) {
            DialogExclusion exc = map.get(Long.valueOf(did));
            if (exc == null && did != 0) {
                exc = map.get(Long.valueOf(-did));
            }
            if (exc == null) return 0;
            return isReading ? exc.reading : exc.typing;
        }

        public static void set(long did, int reading, int typing) {
            if (did == 0) return;
            if (reading == 0 && typing == 0) {
                remove(did);
                return;
            }
            map.put(Long.valueOf(did), new DialogExclusion(did, reading, typing));
            if (Main.db != null) {
                Main.db.saveExclusion(did, reading, typing);
            }
        }

        public static void remove(long did) {
            map.remove(Long.valueOf(did));
            if (Main.db != null) {
                Main.db.removeExclusion(did);
            }
        }

        public static List<DialogExclusion> all() {
            return new ArrayList<>(map.values());
        }
    }

    // ==================== Feature 3: Regex Filters ====================
    public static class RegexFiltersStore {
        private static final int FLAGS = Pattern.CASE_INSENSITIVE | Pattern.MULTILINE | Pattern.DOTALL;
        private static final List<String> filters = new java.util.concurrent.CopyOnWriteArrayList<>();
        private static final List<Pattern> patterns = new java.util.concurrent.CopyOnWriteArrayList<>();

        public static void load(List<String> list) {
            filters.clear();
            patterns.clear();
            if (list != null) {
                for (String s : list) {
                    addInternal(s);
                }
            }
            if (Main.hm != null && !patterns.isEmpty()) {
                Main.hm.ensureDynamicHooks();
            }
        }

        private static void addInternal(String regex) {
            if (regex == null || regex.trim().isEmpty()) return;
            String r = regex.trim();
            if (!filters.contains(r)) {
                filters.add(r);
                try {
                    patterns.add(Pattern.compile(r, FLAGS));
                } catch (Exception e) {}
            }
        }

        public static void add(String regex) {
            addInternal(regex);
            if (Main.db != null) {
                Main.db.addRegex(regex);
            }
            if (Main.hm != null) {
                Main.hm.ensureDynamicHooks();
            }
        }

        public static void remove(String regex) {
            if (regex == null) return;
            String r = regex.trim();
            filters.remove(r);
            patterns.clear();
            for (String f : filters) {
                try {
                    patterns.add(Pattern.compile(f, FLAGS));
                } catch (Exception e) {}
            }
            if (Main.db != null) {
                Main.db.removeRegex(r);
            }
        }

        public static boolean isEmpty() {
            return patterns.isEmpty();
        }

        public static List<String> all() {
            return new ArrayList<>(filters);
        }

        public static boolean isFiltered(MessageObject message) {
            if (message == null || message.isOut() || !Main.cfg.b("filters_enabled", true)) {
                return false;
            }
            if (patterns.isEmpty()) return false;
            String text = null;
            if (message.messageOwner != null && message.messageOwner.message != null && !message.messageOwner.message.isEmpty()) {
                text = message.messageOwner.message;
            } else if (message.messageText != null && message.messageText.length() > 0) {
                text = message.messageText.toString();
            } else if (message.caption != null && message.caption.length() > 0) {
                text = message.caption.toString();
            }
            if (text == null || text.isEmpty()) return false;
            for (Pattern p : patterns) {
                try {
                    if (p.matcher(text).find()) {
                        return true;
                    }
                } catch (Exception e) {}
            }
            return false;
        }
    }

    // ==================== Feature 5: Forward Restrictions ====================
    public static class ForwardRestrictions {
        public static boolean isRestricted(MessageObject message) {
            if (message == null) return false;
            if (message.messageOwner != null && message.messageOwner.noforwards) return true;
            try {
                if (message.isSecretMedia()) return true;
            } catch (Throwable t) {}
            long did = message.getDialogId();
            if (did < 0) {
                try {
                    Object chat = getChatCompat(MessagesController.getInstance(message.currentAccount), -did);
                    if (chat != null && gb(chat, "noforwards", false)) return true;
                } catch (Throwable t) {}
            }
            return false;
        }
    }

    // ==================== Feature 4: Gif Reuploader ====================
    public static class GifReuploader {
        public static boolean needsReupload(Object parent, Object document) {
            if (document == null) return false;
            if (isInst(document, CLS_DOC_ENCRYPTED)) return true;
            MessageObject mo = parent instanceof MessageObject ? (MessageObject) parent : null;
            if (mo != null && ForwardRestrictions.isRestricted(mo)) return true;
            return false;
        }

        public static void reupload(final MessageObject message, final Object document) {
            if (message == null || document == null) return;
            final int account = message.currentAccount;
            AndroidUtilities.runOnUIThread(new Runnable() {
                @Override
                public void run() {
                    try {
                        File file = getPathToAttachCompat(FileLoader.getInstance(account), document, true);
                        if (file == null || !file.exists() || file.length() == 0) {
                            file = getPathToAttachCompat(FileLoader.getInstance(account), document);
                        }
                        if (file != null && file.exists() && file.length() > 0) {
                            sendGifToSaved(account, document, file);
                        } else {
                            loadFileDocCompat(FileLoader.getInstance(account), document, message, 1, 0);
                            AndroidUtilities.runOnUIThread(new Runnable() {
                                int attempts = 0;
                                @Override
                                public void run() {
                                    File f = getPathToAttachCompat(FileLoader.getInstance(account), document, true);
                                    if (f == null || !f.exists()) f = getPathToAttachCompat(FileLoader.getInstance(account), document);
                                    if (f != null && f.exists() && f.length() > 0) {
                                        sendGifToSaved(account, document, f);
                                    } else if (++attempts < 30) {
                                        AndroidUtilities.runOnUIThread(this, 500);
                                    } else {
                                        showErrorBulletin(tr("Не удалось загрузить GIF","Failed to load GIF"));
                                    }
                                }
                            }, 500);
                        }
                    } catch (Throwable t) {
                        Main.err("gifReupload", new Exception(t));
                    }
                }
            });
        }

        private static void sendGifToSaved(final int account, final Object document, final File file) {
            try {
                long selfId = UserConfig.getInstance(account).getClientUserId();
                Object videoDoc = newInst(CLS_TL_DOCUMENT);
                sf(videoDoc, "id", Long.valueOf(0L));
                sf(videoDoc, "date", Integer.valueOf(ConnectionsManager.getInstance(account).getCurrentTime()));
                sf(videoDoc, "mime_type", "video/mp4");
                sf(videoDoc, "size", Long.valueOf(file.length()));
                Object attr = newInst(CLS_DOC_ATTR_VIDEO);
                sf(attr, "supports_streaming", Boolean.TRUE);
                sf(attr, "nosound", Boolean.TRUE);
                sf(attr, "w", Integer.valueOf(320));
                sf(attr, "h", Integer.valueOf(320));
                sf(attr, "duration", Double.valueOf(1.0));
                ArrayList<Object> attrs = gList(videoDoc, "attributes");
                if (attrs == null) { attrs = new ArrayList<>(); sf(videoDoc, "attributes", attrs); }
                if (attr != null) attrs.add(attr);
                Object anim = newInst(CLS_DOC_ATTR_ANIMATED);
                if (anim != null) attrs.add(anim);

                Object params = newInst(CLS_SEND_MSG_PARAMS);
                sf(params, "document", videoDoc);
                sf(params, "path", file.getAbsolutePath());
                sf(params, "peer", Long.valueOf(selfId));
                sendMessageParamsCompat(account, params);

                addRecentGifCompat(account, document, (int) (System.currentTimeMillis() / 1000), true);
                showSuccessBulletin(tr("GIF сохранён в Избранное!","GIF saved to Saved Messages!"));
            } catch (Throwable t) {
                Main.err("sendGifToSaved", new Exception(t));
                showErrorBulletin(tr("Ошибка сохранения GIF","Failed to save GIF"));
            }
        }

        private static void showSuccessBulletin(final String text) {
            AndroidUtilities.runOnUIThread(new Runnable() {
                @Override
                public void run() {
                    BaseFragment fragment = LaunchActivity.getLastFragment();
                    if (fragment != null) {
                        BulletinFactory.of(fragment).createSuccessBulletin(text).show();
                    }
                }
            });
        }

        private static void showErrorBulletin(final String text) {
            AndroidUtilities.runOnUIThread(new Runnable() {
                @Override
                public void run() {
                    BaseFragment fragment = LaunchActivity.getLastFragment();
                    if (fragment != null) {
                        BulletinFactory.of(fragment).createErrorBulletin(text).show();
                    }
                }
            });
        }
    }

    public static final String VERSION = "1.2.80";

    public static final int VERSION_CODE = 201;

    private static final ConcurrentHashMap<Long, String> channelLastTitle = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<Long, java.util.concurrent.CopyOnWriteArrayList<String[]>> channelRenameHistory = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, String> renamePrevByMsg = new ConcurrentHashMap<>();
    private static volatile boolean channelTitlesLoaded = false;
    private static volatile boolean channelTitlesReady = false;

    static void loadChannelTitlesAsync() {
        if (channelTitlesLoaded || db == null) {
            return;
        }
        channelTitlesLoaded = true;
        db.postToDbThread(new Runnable() {
            @Override
            public void run() {
                try {
                    if (db != null) {
                        db.loadChannelTitles();
                    }
                } finally {
                    channelTitlesReady = true;
                }
            }
        });
    }

    static void onChannelTitleSeen(int account, long chatId, String title) {
        if (!loaded || !channelTitlesReady || cfg == null || !cfg.b("track_channel_title", false) || chatId <= 0L || title == null || title.isEmpty()) {
            return;
        }
        String prev = channelLastTitle.get(Long.valueOf(chatId));
        if (prev == null) {
            if (channelLastTitle.putIfAbsent(Long.valueOf(chatId), title) == null && db != null) {
                db.saveChannelTitle(account, chatId, "", title, System.currentTimeMillis());
            }
            return;
        }
        if (!prev.equals(title)) {
            channelLastTitle.put(Long.valueOf(chatId), title);
            long now = System.currentTimeMillis();
            appendChannelRenameCache(chatId, prev, title, now);
            if (db != null) {
                db.saveChannelTitle(account, chatId, prev, title, now);
            }
        }
    }

    static void appendChannelRenameCache(long chatId, String oldTitle, String newTitle, long ts) {
        if (oldTitle == null || oldTitle.isEmpty() || newTitle == null || newTitle.isEmpty() || oldTitle.equals(newTitle)) {
            return;
        }
        Long key = Long.valueOf(chatId);
        java.util.concurrent.CopyOnWriteArrayList<String[]> list = channelRenameHistory.get(key);
        if (list == null) {
            java.util.concurrent.CopyOnWriteArrayList<String[]> created = new java.util.concurrent.CopyOnWriteArrayList<>();
            java.util.concurrent.CopyOnWriteArrayList<String[]> existing = channelRenameHistory.putIfAbsent(key, created);
            list = existing != null ? existing : created;
        }
        list.add(new String[]{oldTitle, newTitle, String.valueOf(ts)});
        while (list.size() > 50) {
            try { list.remove(0); } catch (Throwable ignored) { break; }
        }
    }

    static String findPrevChannelTitle(long chatId, int mid, String newTitle) {
        if (chatId <= 0L || newTitle == null || newTitle.isEmpty()) {
            return null;
        }
        String msgKey = chatId + ":" + mid;
        String cached = mid > 0 ? renamePrevByMsg.get(msgKey) : null;
        if (cached != null && !cached.isEmpty() && !cached.equals(newTitle)) {
            return cached;
        }
        java.util.concurrent.CopyOnWriteArrayList<String[]> list = channelRenameHistory.get(Long.valueOf(chatId));
        if (list != null) {
            for (int i = list.size() - 1; i >= 0; i--) {
                String[] entry = list.get(i);
                if (entry != null && entry.length >= 2 && newTitle.equals(entry[1]) && !entry[0].isEmpty() && !entry[0].equals(newTitle)) {
                    if (mid > 0) {
                        if (renamePrevByMsg.size() > 500) {
                            renamePrevByMsg.clear();
                        }
                        renamePrevByMsg.put(msgKey, entry[0]);
                    }
                    return entry[0];
                }
            }
        }
        return null;
    }

    public static class ChannelTitleHistoryFragment extends BaseFragment {
        private RecyclerListView listView;
        private org.telegram.ui.Components.EmptyTextProgressView emptyView;
        private ActionBarMenuItem clearItem;
        private final ArrayList<String[]> items = new ArrayList<>();
        private RecyclerView.Adapter adapter;

        private Object findChat(long cid) {
            try {
                MessagesController mc = MessagesController.getInstance(getCurrentAccount());
                return mc != null ? getChatCompat(mc, cid) : null;
            } catch (Throwable ignored) {}
            return null;
        }

        private void loadData() {
            if (db == null) {
                items.clear();
                if (adapter != null) adapter.notifyDataSetChanged();
                updateClearButton();
                return;
            }
            final int acc = getCurrentAccount();
            db.postToDbThread(new Runnable() {
                @Override
                public void run() {
                    final ArrayList<String[]> raw = db != null ? db.listChannelRenames(acc, 200) : new ArrayList<String[]>();
                    final ArrayList<String[]> filtered = new ArrayList<>();
                    MessagesController mc = null;
                    try { mc = MessagesController.getInstance(acc); } catch (Throwable ignored) {}
                    for (int i = 0; i < raw.size(); i++) {
                        String[] r = raw.get(i);
                        int rowAcc = -1;
                        long cid = 0L;
                        try { rowAcc = r.length > 4 ? Integer.parseInt(r[4]) : -1; } catch (Throwable ignored) {}
                        try { cid = Long.parseLong(r[0]); } catch (Throwable ignored) {}
                        if (rowAcc == acc) {
                            filtered.add(r);
                        } else if (rowAcc == -1 && mc != null && getChatCompat(mc, cid) != null) {
                            filtered.add(r);
                        }
                    }
                    if (H == null) return;
                    H.post(new Runnable() {
                        @Override
                        public void run() {
                            items.clear();
                            items.addAll(filtered);
                            if (adapter != null) {
                                adapter.notifyDataSetChanged();
                            }
                            updateClearButton();
                        }
                    });
                }
            });
        }

        private void updateClearButton() {
            if (clearItem != null) {
                clearItem.setVisibility(items.isEmpty() ? View.GONE : View.VISIBLE);
            }
        }

        @Override
        public View createView(Context context) {
            final boolean ru = isRu();
            actionBar.setBackButtonImage(resDrawable("ic_ab_back"));
            actionBar.setAllowOverlayTitle(true);
            actionBar.setTitle(ru ? "История названий каналов" : "Channel rename history");
            clearItem = actionBar.createMenu().addItem(1, resDrawable("msg_delete"));
            clearItem.setContentDescription(ru ? "Очистить" : "Clear");
            clearItem.setVisibility(View.GONE);
            actionBar.setActionBarMenuOnItemClick(new ActionBar.ActionBarMenuOnItemClick() {
                @Override
                public void onItemClick(int id) {
                    if (id == -1) {
                        finishFragment();
                    } else if (id == 1) {
                        org.telegram.ui.ActionBar.AlertDialog.Builder b = new org.telegram.ui.ActionBar.AlertDialog.Builder(context);
                        b.setTitle(ru ? "Очистить историю?" : "Clear history?");
                        b.setMessage(ru ? "Все зафиксированные переименования каналов будут удалены." : "All recorded channel renames will be deleted.");
                        b.setPositiveButton(ru ? "Очистить" : "Clear", new org.telegram.ui.ActionBar.AlertDialog.OnButtonClickListener() {
                            @Override
                            public void onClick(org.telegram.ui.ActionBar.AlertDialog d, int w) {
                                int acc = getCurrentAccount();
                                for (int i = 0; i < items.size(); i++) {
                                    long cid = 0L;
                                    try { cid = Long.parseLong(items.get(i)[0]); } catch (Throwable ignored) {}
                                    if (cid > 0L) {
                                        channelRenameHistory.remove(Long.valueOf(cid));
                                    }
                                }
                                renamePrevByMsg.clear();
                                if (db != null) {
                                    db.clearChannelTitles(acc);
                                }
                                items.clear();
                                if (adapter != null) {
                                    adapter.notifyDataSetChanged();
                                }
                                updateClearButton();
                            }
                        });
                        b.setNegativeButton(ru ? "Отмена" : "Cancel", null);
                        org.telegram.ui.ActionBar.AlertDialog dialog = b.create();
                        showDialog(dialog);
                        android.view.View button = dialog.getButton(android.content.DialogInterface.BUTTON_POSITIVE);
                        if (button instanceof TextView) {
                            ((TextView) button).setTextColor(Theme.getColor(Theme.key_text_RedBold));
                        }
                    }
                }
            });

            FrameLayout root = new FrameLayout(context);
            root.setBackgroundColor(Theme.getColor(Theme.key_windowBackgroundGray));

            emptyView = new org.telegram.ui.Components.EmptyTextProgressView(context);
            emptyView.setShowAtCenter(true);
            emptyView.setText(ru ? "Пока нет зафиксированных переименований каналов" : "No recorded channel renames yet");
            emptyView.showTextView();
            root.addView(emptyView, LayoutHelper.createFrame(-1, -1));

            listView = new RecyclerListView(context);
            listView.setLayoutManager(new LinearLayoutManager(context, LinearLayoutManager.VERTICAL, false));
            listView.setVerticalScrollBarEnabled(false);
            listView.setEmptyView(emptyView);
            listView.setBackgroundColor(Theme.getColor(Theme.key_windowBackgroundWhite));

            final SimpleDateFormat df = new SimpleDateFormat("dd.MM.yy HH:mm", Locale.getDefault());
            adapter = new RecyclerView.Adapter<RecyclerView.ViewHolder>() {
                @Override
                public int getItemCount() {
                    return items.size();
                }

                @Override
                public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
                    LinearLayout row = new LinearLayout(parent.getContext());
                    row.setOrientation(LinearLayout.VERTICAL);
                    row.setBackground(Theme.getSelectorDrawable(true));
                    row.setLayoutParams(new RecyclerView.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

                    LinearLayout content = new LinearLayout(parent.getContext());
                    content.setOrientation(LinearLayout.HORIZONTAL);
                    content.setGravity(Gravity.CENTER_VERTICAL);
                    content.setPadding(AndroidUtilities.dp(16), AndroidUtilities.dp(10), AndroidUtilities.dp(16), AndroidUtilities.dp(10));

                    BackupImageView avatar = new BackupImageView(parent.getContext());
                    avatar.setRoundRadius(AndroidUtilities.dp(22));
                    content.addView(avatar, LayoutHelper.createLinear(44, 44, Gravity.CENTER_VERTICAL, 0, 0, 12, 0));

                    LinearLayout textCol = new LinearLayout(parent.getContext());
                    textCol.setOrientation(LinearLayout.VERTICAL);

                    LinearLayout topLine = new LinearLayout(parent.getContext());
                    topLine.setOrientation(LinearLayout.HORIZONTAL);
                    topLine.setGravity(Gravity.CENTER_VERTICAL);

                    TextView titleView = new TextView(parent.getContext());
                    titleView.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 16);
                    titleView.setTypeface(AndroidUtilities.bold());
                    titleView.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteBlackText));
                    titleView.setSingleLine(true);
                    titleView.setEllipsize(TextUtils.TruncateAt.END);
                    topLine.addView(titleView, LayoutHelper.createLinear(0, -2, 1.0f, Gravity.CENTER_VERTICAL, 0, 0, 8, 0));

                    TextView dateView = new TextView(parent.getContext());
                    dateView.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 12);
                    dateView.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteGrayText3));
                    dateView.setSingleLine(true);
                    topLine.addView(dateView, LayoutHelper.createLinear(-2, -2, Gravity.CENTER_VERTICAL));

                    textCol.addView(topLine, LayoutHelper.createLinear(-1, -2, 0, 0, 0, 3));

                    TextView diffView = new TextView(parent.getContext());
                    diffView.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 14);
                    diffView.setMaxLines(2);
                    diffView.setEllipsize(TextUtils.TruncateAt.END);
                    textCol.addView(diffView, LayoutHelper.createLinear(-1, -2));

                    content.addView(textCol, LayoutHelper.createLinear(0, -2, 1.0f, Gravity.CENTER_VERTICAL));
                    row.addView(content, LayoutHelper.createLinear(-1, -2));

                    View divider = new View(parent.getContext());
                    divider.setBackgroundColor(Theme.getColor(Theme.key_divider));
                    LinearLayout.LayoutParams divLp = LayoutHelper.createLinear(-1, 1);
                    divLp.height = 1;
                    divLp.leftMargin = AndroidUtilities.dp(72);
                    row.addView(divider, divLp);

                    avatar.setTag("av");
                    titleView.setTag("ti");
                    dateView.setTag("dt");
                    diffView.setTag("df");
                    divider.setTag("dv");
                    return new RecyclerListView.Holder(row);
                }

                @Override
                public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
                    String[] r = items.get(position);
                    long cid = 0L;
                    long ts = 0L;
                    try { cid = Long.parseLong(r[0]); } catch (Throwable ignored) {}
                    try { ts = Long.parseLong(r[3]); } catch (Throwable ignored) {}
                    String oldTitle = r[1] != null ? r[1] : "";
                    String newTitle = r[2] != null ? r[2] : "";

                    Object ch = findChat(cid);
                    String chTitle = ch != null ? gs(ch, "title") : null;
                    String curName = (chTitle != null && !chTitle.isEmpty()) ? chTitle : newTitle;

                    BackupImageView avatar = holder.itemView.findViewWithTag("av");
                    TextView titleView = holder.itemView.findViewWithTag("ti");
                    TextView dateView = holder.itemView.findViewWithTag("dt");
                    TextView diffView = holder.itemView.findViewWithTag("df");
                    View divider = holder.itemView.findViewWithTag("dv");

                    org.telegram.ui.Components.AvatarDrawable ad = new org.telegram.ui.Components.AvatarDrawable();
                    if (ch != null) {
                        setAvatarInfoCompat(ad, ch);
                        if (ch instanceof TLObject) avatar.setForUserOrChat((TLObject) ch, ad);
                    } else {
                        ad.setInfo(cid, curName, null);
                        avatar.setImageDrawable(ad);
                    }

                    titleView.setText(curName);
                    dateView.setText(ts > 0L ? df.format(new Date(ts)) : "");

                    SpannableStringBuilder sb = new SpannableStringBuilder();
                    int oldStart = sb.length();
                    sb.append(oldTitle);
                    int oldEnd = sb.length();
                    sb.setSpan(new android.text.style.ForegroundColorSpan(Theme.getColor(Theme.key_text_RedRegular)), oldStart, oldEnd, android.text.Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                    sb.setSpan(new android.text.style.StrikethroughSpan(), oldStart, oldEnd, android.text.Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);

                    int arrowStart = sb.length();
                    sb.append("  →  ");
                    sb.setSpan(new android.text.style.ForegroundColorSpan(Theme.getColor(Theme.key_windowBackgroundWhiteGrayText)), arrowStart, sb.length(), android.text.Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);

                    int newStart = sb.length();
                    sb.append(newTitle);
                    sb.setSpan(new android.text.style.ForegroundColorSpan(Theme.getColor(Theme.key_windowBackgroundWhiteBlueText4)), newStart, sb.length(), android.text.Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                    diffView.setText(sb);

                    if (divider != null) {
                        divider.setVisibility(position == items.size() - 1 ? View.GONE : View.VISIBLE);
                    }
                }
            };
            listView.setAdapter(adapter);
            listView.setOnItemClickListener(new RecyclerListView.OnItemClickListener() {
                @Override
                public void onItemClick(View view, int position) {
                    if (position < 0 || position >= items.size()) {
                        return;
                    }
                    long cid = 0L;
                    try { cid = Long.parseLong(items.get(position)[0]); } catch (Throwable ignored) {}
                    if (cid > 0L) {
                        try {
                            Bundle args = new Bundle();
                            args.putLong("chat_id", cid);
                            presentFragment(new ChatActivity(args));
                        } catch (Throwable ignored) {}
                    }
                }
            });

            root.addView(listView, LayoutHelper.createFrame(-1, -1));
            fragmentView = root;
            loadData();
            return fragmentView;
        }
    }

    public static void pyShowChannelTitleHistory() {
        if (H == null) {
            return;
        }
        H.post(new Runnable() {
            @Override
            public void run() {
                try {
                    BaseFragment frag = LaunchActivity.getSafeLastFragment();
                    if (frag != null) {
                        frag.presentFragment(new ChannelTitleHistoryFragment());
                    }
                } catch (Throwable t) {
                    err("pyShowChannelTitleHistory", new Exception(t));
                }
            }
        });
    }

    private static final Set<Long> realPremiumUsers = ConcurrentHashMap.newKeySet();
    private static final Set<Long> fakedPremiumUsers = ConcurrentHashMap.newKeySet();

    private static final java.util.concurrent.ExecutorService BG_EXEC = java.util.concurrent.Executors.newCachedThreadPool();

    private static void runBg(Runnable r) {
        if (r != null) {
            BG_EXEC.execute(r);
        }
    }

    private static Config cfg;

    private static VaultDb db;

    private static Drawable delIcon;

    private static HookManager hm;

    private static PowerManager.WakeLock keepLock;

    private static volatile boolean loaded = false;

    private static volatile long loadElapsedMs = 0L;

    private static volatile boolean presenceLoopStarted = false;

    private static final Set<String> myDelMids = ConcurrentHashMap.newKeySet();

    public static volatile boolean openDelCustPending = false;

    private static final Set<String> justPurged = ConcurrentHashMap.newKeySet();

    private static final Set<String> keepInChat = ConcurrentHashMap.newKeySet();

    private static final Set<String> reentryMids = ConcurrentHashMap.newKeySet();

    private static final Map<ChatActivity, Boolean> injectedMenus = new WeakHashMap();

    private static final Set<Long> injectedMenuIds = ConcurrentHashMap.newKeySet();

    private static final Set<Long> myOutMids = ConcurrentHashMap.newKeySet();

    private static final Map<Long, Integer> pendingReadDialogs = new ConcurrentHashMap<>();

    private static volatile long lastOffline = 0;

    private static final Set<Long> presenceTracked = ConcurrentHashMap.newKeySet();

    private static final Map<Long, ArrayList<long[]>> presenceRecords = new ConcurrentHashMap();

    private static final Map<Long, Long> presenceLastSeen = new ConcurrentHashMap();

    private static final Map<Long, Long> presenceLamp = new ConcurrentHashMap();

    private static final Map<Long, long[]> presenceOpen = new ConcurrentHashMap();

    private static boolean presenceDirty = false;

    private static final Runnable keepTick = new Runnable() {

        @Override // java.lang.Runnable

        public void run() {

            if (Main.cfg != null) {

                if (Main.cfg.b("keep_app_alive", false)) {

                    if (Main.cfg.isGhost()) {

                        Main.sendOffline();

                    }

                    if (Main.H != null) {

                        Main.H.postDelayed(this, 20000L);

                    }

                }

            }

        }

    };

    private static final Runnable presenceTick = new Runnable() {

        @Override // java.lang.Runnable

        public void run() {

            if (!Main.loaded) {

                return;

            }

            try {

                Main.presenceTickInternal();

            } catch (Exception e) {

            }

            if (Main.loaded && Main.H != null) {

                Main.H.postDelayed(this, 5000L);

            }

        }

    };

    private static final Set<Long> purgeDialogs = ConcurrentHashMap.newKeySet();

    static boolean access$3800() {

        return ownDelSkip();

    }

    public static void load() {

        if (loaded) {

            return;

        }

        loaded = true;
        loadElapsedMs = SystemClock.elapsedRealtime();
        installCrashTracer();

        H = new Handler(Looper.getMainLooper());

        try {

            Context context = ApplicationLoader.applicationContext;

            cfg = new Config(context);

            db = new VaultDb(context);

            try {

                initDelIcon();

            } catch (Throwable ignored) {

            }

            hm = new HookManager();

            if (!cfg.b("fake_premium", false)) {
                runBg(new Runnable() {
                    @Override
                    public void run() {
                        snapshotRealPremiumUsers();
                    }
                });
            }

            hm.init();

            if (cfg.b("hide_ads", true) || cfg.b("hide_feed_ads", true)) {

                H.postDelayed(new Runnable() {

                    @Override

                    public void run() {

                        if (loaded) {

                            cleanupAds();

                        }

                    }

                }, 2000L);

            }

            updateKeepAlive();

            if (cfg.b("fake_premium", false)) {

                applyLocalPremium();

            }

            if (cfg.b("presence_track", false) || cfg.b("save_last_online", false)) {

                presenceLoopStarted = true;

                loadPresence();

                startPresenceLoop();

            }

            new Thread(new Runnable() {

                @Override // java.lang.Runnable

                public final void run() {

                    Main.lambda$load$0();

                }

            }).start();

        } catch (Exception e2) {

            err("load", e2);

        }

    }

    static void lambda$load$0() {

        try {

            getAttachDir();

        } catch (Exception e) {

        }

    }

    public static void unload() {

        loaded = false;

        if (hm != null) {

            hm.onUnload();

        }

        if (cfg != null && cfg.b("fake_premium", false)) {

            revertPremium();

        }

        stopKeepAlive();

        savePresence();

        presenceLoopStarted = false;
        channelTitlesLoaded = false;
        channelTitlesReady = false;

        if (H != null) {

            try {

                H.removeCallbacksAndMessages(null);

            } catch (Throwable ignored) {}

        }

        if (db != null) {

            try {

                db.close();

            } catch (Throwable ignored) {}

            db = null;

        }

        try {

            if (installedCrashHandler != null && Thread.getDefaultUncaughtExceptionHandler() == installedCrashHandler) {

                Thread.setDefaultUncaughtExceptionHandler(origCrashHandler);

            }

            installedCrashHandler = null;

        } catch (Throwable ignored) {}

    }

    public static void pyShowDeletedList() {

        showDeletedList();

    }

    public static void pyPurgeChatDeleted(final long j) {

        ui(new Runnable() {

            @Override // java.lang.Runnable

            public final void run() {

                Main.lambda$pyPurgeChatDeleted$1(j);

            }

        });

    }

    public static void pyClearAllDeleted() {
        clearAllDeletedData(null);
    }

    public static void clearAllDeletedData(final Runnable onDone) {
        final VaultDb localDb = db;
        Runnable bgRead = new Runnable() {
            @Override
            public void run() {
                final Map<Long, ArrayList<Integer>> allDeleted;
                try {
                    allDeleted = (localDb != null) ? localDb.getAllDeletedByDialog() : new HashMap<Long, ArrayList<Integer>>();
                    for (Map.Entry<Long, Set<Integer>> entry : deletedStore.entrySet()) {
                        long d = entry.getKey();
                        Set<Integer> set = entry.getValue();
                        if (set != null && !set.isEmpty()) {
                            ArrayList<Integer> list = allDeleted.get(d);
                            if (list == null) {
                                list = new ArrayList<>(set);
                                allDeleted.put(d, list);
                            } else {
                                for (Integer mid : set) {
                                    if (!list.contains(mid)) list.add(mid);
                                }
                            }
                        }
                    }
                    if (localDb != null) {
                        localDb.clearAllDeleted();
                    }
                } catch (Throwable t) {
                    err("clearAllDeletedData", new Exception(t));
                    if (onDone != null) ui(onDone);
                    return;
                }
                ui(new Runnable() {
                    @Override
                    public void run() {
                        try {
                            int account = UserConfig.selectedAccount;
                            for (Map.Entry<Long, ArrayList<Integer>> entry : allDeleted.entrySet()) {
                                long did = entry.getKey();
                                ArrayList<Integer> mids = entry.getValue();
                                if (mids == null || mids.isEmpty()) continue;
                                purgeDialogs.add(Long.valueOf(did));
                                HookManager.DeletionBypass.allow(did, mids);
                                try {
                                    int channelId = 0;
                                    if (did < -1000000000000L) {
                                        channelId = (int) (-did - 1000000000000L);
                                    }
                                    MessagesController.getInstance(account).deleteMessages(new ArrayList<>(mids), null, null, did, channelId, false, 0);
                                } catch (Throwable t) {
                                    err("delAllMsg", new Exception(t));
                                }
                            }

                            BaseFragment frag = LaunchActivity.getLastFragment();
                            if (frag instanceof ChatActivity) {
                                ChatActivity ca = (ChatActivity) frag;
                                long openDid = ca.getDialogId();
                                ArrayList<Integer> openMids = allDeleted.get(openDid);
                                if (openMids == null && openDid < -1000000000000L) {
                                    openMids = allDeleted.get(-(-openDid - 1000000000000L));
                                }
                                if (openMids != null && !openMids.isEmpty()) {
                                    animatePurge(openDid, openMids);
                                }
                                try {
                                    Field messagesField = ChatActivity.class.getDeclaredField("messages");
                                    messagesField.setAccessible(true);
                                    ArrayList messages = (ArrayList) messagesField.get(ca);
                                    if (messages != null) {
                                        Iterator it = messages.iterator();
                                        boolean changed = false;
                                        while (it.hasNext()) {
                                            Object obj = it.next();
                                            if (obj instanceof MessageObject) {
                                                MessageObject mo = (MessageObject) obj;
                                                if (mo.deleted || isDeletedMsg(mo)) {
                                                    it.remove();
                                                    changed = true;
                                                }
                                            }
                                        }
                                        if (changed) {
                                            ca.updateMessagesVisiblePart(true);
                                            ViewGroup chatListView = ca.getChatListView();
                                            if (chatListView instanceof RecyclerView) {
                                                RecyclerView.Adapter adapter = ((RecyclerView) chatListView).getAdapter();
                                                if (adapter != null) adapter.notifyDataSetChanged();
                                            }
                                        }
                                    }
                                } catch (Throwable ignored) {}
                            }

                            deletedStore.clear();
                            justPurged.clear();
                            readDatesCache.clear();
                            refreshCells();
                        } catch (Throwable t) {
                            err("clearAllDeletedData", new Exception(t));
                        }
                        if (onDone != null) onDone.run();
                    }
                });
            }
        };
        if (localDb != null) {
            localDb.postToDbThread(bgRead);
        } else {
            runBg(bgRead);
        }
    }

    public static void pySyncAllChats() {
        ui(new Runnable() {
            @Override
            public final void run() {
                try {
                    syncAllChatsFromCloud(null);
                } catch (Exception e) {
                    err("pySyncAll", e);
                }
            }
        });
    }

    public static void syncAllChatsFromCloud(final Runnable onDone) {
        try {
            final int account = UserConfig.selectedAccount;
            final MessagesController mc = MessagesController.getInstance(account);
            final Set<Long> dialogIds = new LinkedHashSet<>();

            try {
                ArrayList<?> d0 = mc.getDialogs(0);
                if (d0 != null) {
                    for (Object d : d0) {
                        long id = d != null ? gl(d, "id", 0L) : 0L;
                        if (id != 0) dialogIds.add(id);
                    }
                }
            } catch (Throwable ignored) {}

            try {
                ArrayList<?> d1 = mc.getDialogs(1);
                if (d1 != null) {
                    for (Object d : d1) {
                        long id = d != null ? gl(d, "id", 0L) : 0L;
                        if (id != 0) dialogIds.add(id);
                    }
                }
            } catch (Throwable ignored) {}

            try {
                Field fAll = MessagesController.class.getDeclaredField("allDialogs");
                fAll.setAccessible(true);
                ArrayList all = (ArrayList) fAll.get(mc);
                if (all != null) {
                    for (Object o : all) {
                        if (isInst(o, CLS_DIALOG)) {
                            long id = gl(o, "id", 0L);
                            if (id != 0) dialogIds.add(id);
                        }
                    }
                }
            } catch (Throwable ignored) {}

            BaseFragment frag = LaunchActivity.getLastFragment();
            final ChatActivity openCa = (frag instanceof ChatActivity) ? (ChatActivity) frag : null;
            if (openCa != null && openCa.getDialogId() != 0) {
                dialogIds.add(openCa.getDialogId());
            }

            if (dialogIds.isEmpty()) {
                if (onDone != null) onDone.run();
                return;
            }

            final AtomicInteger pending = new AtomicInteger(dialogIds.size());
            final ConnectionsManager cm = ConnectionsManager.getInstance(account);

            for (final Long didObj : dialogIds) {
                final long did = didObj;
                Object peer = getInputPeerCompat(mc, did);
                if (peer == null) {
                    if (pending.decrementAndGet() == 0) {
                        finishSyncAll(account, openCa, onDone);
                    }
                    continue;
                }

                Object req = newInst(CLS_REQ_MSG_GET_HISTORY);
                sf(req, "peer", peer);
                sf(req, "limit", Integer.valueOf(50));
                sf(req, "offset_id", Integer.valueOf(0));

                sendReqCompat(cm, req, new RespCb() {
                    @Override
                    public void run(final Object response, final Object error) {
                        try {
                            if (isInst(response, CLS_MESSAGES_MESSAGES)) {
                                final ArrayList<Object> msgs = gList(response, "messages");
                                if (msgs != null && !msgs.isEmpty()) {
                                    for (Object m : msgs) {
                                        if (m != null) sf(m, "dialog_id", Long.valueOf(did));
                                    }
                                    putMessagesCompat(account, msgs, false, true, false, 0, false, 0, 0);

                                    if (openCa != null && openCa.getDialogId() == did) {
                                        AndroidUtilities.runOnUIThread(new Runnable() {
                                            @Override
                                            public void run() {
                                                try {
                                                    ArrayList<MessageObject> newObjects = new ArrayList<>();
                                                    for (Object m : msgs) {
                                                        if (m != null) {
                                                            MessageObject nmo = newMessageObjectCompat(account, m, false, false);
                                                            if (nmo != null) newObjects.add(nmo);
                                                        }
                                                    }
                                                    if (openCa.messages != null) {
                                                        for (MessageObject newMo : newObjects) {
                                                            boolean found = false;
                                                            for (int i = 0; i < openCa.messages.size(); i++) {
                                                                MessageObject cur = openCa.messages.get(i);
                                                                if (cur != null && cur.getId() == newMo.getId()) {
                                                                    cur.deleted = false;
                                                                    setMessageOwnerCompat(cur, getMessageOwnerCompat(newMo));
                                                                    found = true;
                                                                    break;
                                                                }
                                                            }
                                                            if (!found) {
                                                                openCa.messages.add(newMo);
                                                            }
                                                        }
                                                    }
                                                    openCa.updateMessagesVisiblePart(true);
                                                    Main.forceUpdateViews(account, did, null);
                                                } catch (Throwable ignored) {}
                                            }
                                        });
                                    }
                                }
                            }
                        } catch (Throwable t) {
                            err("syncChatResp", new Exception(t));
                        } finally {
                            if (pending.decrementAndGet() == 0) {
                                finishSyncAll(account, openCa, onDone);
                            }
                        }
                    }
                });
            }
        } catch (Throwable t) {
            err("syncAllChats", new Exception(t));
            if (onDone != null) onDone.run();
        }
    }

    private static void finishSyncAll(final int account, final ChatActivity openCa, final Runnable onDone) {
        AndroidUtilities.runOnUIThread(new Runnable() {
            @Override
            public void run() {
                try {
                    refreshCells();
                    BaseFragment frag = LaunchActivity.getLastFragment();
                    if (frag != null) {
                        BulletinFactory.of(frag).createSuccessBulletin(tr("Все чаты успешно синхронизированы с сервером","All chats synced with server")).show();
                    }
                } catch (Throwable ignored) {}
                if (onDone != null) onDone.run();
            }
        });
    }

    public static void reloadChatFromCloud(final ChatActivity ca) {
        if (ca == null) return;
        try {
            final long did = ca.getDialogId();
            if (did == 0) return;
            final int account = ca.getCurrentAccount();
            Object req = newInst(CLS_REQ_MSG_GET_HISTORY);
            sf(req, "peer", getInputPeerCompat(MessagesController.getInstance(account), did));
            sf(req, "limit", Integer.valueOf(100));
            sf(req, "offset_id", Integer.valueOf(0));
            sendReqCompat(ConnectionsManager.getInstance(account), req, new RespCb() {
                @Override
                public void run(final Object response, final Object error) {
                    AndroidUtilities.runOnUIThread(new Runnable() {
                        @Override
                        public void run() {
                            try {
                                if (isInst(response, CLS_MESSAGES_MESSAGES)) {
                                    ArrayList<Object> msgs = gList(response, "messages");
                                    if (msgs != null && !msgs.isEmpty()) {
                                        for (Object m : msgs) {
                                            if (m != null) sf(m, "dialog_id", Long.valueOf(did));
                                        }
                                        putMessagesCompat(account, msgs, false, true, false, 0, false, 0, 0);
                                        ArrayList<MessageObject> newObjects = new ArrayList<>();
                                        for (Object m : msgs) {
                                            if (m != null) {
                                                MessageObject nmo = newMessageObjectCompat(account, m, false, false);
                                                if (nmo != null) newObjects.add(nmo);
                                            }
                                        }
                                        if (ca.messages != null) {
                                            for (MessageObject newMo : newObjects) {
                                                boolean found = false;
                                                for (int i = 0; i < ca.messages.size(); i++) {
                                                    MessageObject cur = ca.messages.get(i);
                                                    if (cur != null && cur.getId() == newMo.getId()) {
                                                        cur.deleted = false;
                                                        setMessageOwnerCompat(cur, getMessageOwnerCompat(newMo));
                                                        found = true;
                                                        break;
                                                    }
                                                }
                                                if (!found) {
                                                    ca.messages.add(newMo);
                                                }
                                            }
                                        }
                                        ca.updateMessagesVisiblePart(true);
                                        Main.forceUpdateViews(account, did, null);
                                        BulletinFactory.of(ca).createSuccessBulletin(tr("История чата синхронизирована с сервером","Chat history synced with server")).show();
                                    }
                                }
                            } catch (Throwable t) {
                                err("reloadChatRes", new Exception(t));
                            }
                        }
                    });
                }
            });
        } catch (Throwable t) {
            err("reloadChatFromCloud", new Exception(t));
        }
    }

    static void lambda$pyPurgeChatDeleted$1(long j) {

        try {

            purgeChatDeleted(j);

        } catch (Exception e) {

            err("purgeChat", e);

        }

    }

    

    public static void purgeChatDeleted(long j) {

        if (j == 0 || db == null || !loaded) {

            return;

        }

        final ArrayList<Integer> removedMids = db.getRemovedMids(j);

        purgeDialogs.add(Long.valueOf(j));

        if (removedMids != null && !removedMids.isEmpty()) {

            try {

                HookManager.DeletionBypass.allow(j, removedMids);

                AndroidUtilities.runOnUIThread(new Runnable() {

                    @Override

                    public void run() {

                        MessagesController.getInstance(UserConfig.selectedAccount).deleteMessages(new ArrayList<>(removedMids), null, null, j, 0, false, 0);

                    }

                });

            } catch (Exception e) {

                err("purge1", e);

            }

        }

        db.purgeAllForDialogAsync(j, new Runnable() {

            @Override

            public void run() {

                animatePurge(j, removedMids);

            }

        });

        final long purgeDialog = j;

        new Thread(new Runnable() {

            @Override // java.lang.Runnable

            public final void run() {

                try {

                    Thread.sleep(1000L);

                } catch (Exception e) {

                }

purgeDialogs.remove(Long.valueOf(purgeDialog));

            }

        }).start();

    }

    private static void animatePurge(long dialogId, ArrayList<Integer> mids) {

        if (mids == null || mids.isEmpty()) return;

        final long fDialogId = dialogId;

        final ArrayList<Integer> fMids = mids;

        ui(new Runnable() {

            @Override

            public void run() {

                try {

                    ChatActivity chatActivity = (ChatActivity) LaunchActivity.getLastFragment();

                    if (!(chatActivity instanceof ChatActivity)) return;

                    Field messagesField = ChatActivity.class.getDeclaredField("messages");

                    messagesField.setAccessible(true);

                    ArrayList messages = (ArrayList) messagesField.get(chatActivity);

                    if (messages == null) return;

                    Set<Integer> toRemove = new HashSet<>(fMids);

                    ArrayList<Integer> positions = new ArrayList<>();

                    Iterator it = messages.iterator();

                    int pos = 0;

                    while (it.hasNext()) {

                        Object msg = it.next();

                        if (!(msg instanceof MessageObject)) { pos++; continue; }

                        MessageObject mo = (MessageObject) msg;

                        if (!toRemove.contains(Integer.valueOf(mo.getId()))) { pos++; continue; }

                        it.remove();

                        positions.add(pos);

                        pos++;

                    }

                    if (positions.isEmpty()) return;

                    ViewGroup chatListView = chatActivity.getChatListView();

                    if (!(chatListView instanceof RecyclerView)) return;

                    RecyclerView.Adapter adapter = ((RecyclerView) chatListView).getAdapter();

                    if (adapter == null) return;

                    for (int i = positions.size() - 1; i >= 0; i--) {

                        adapter.notifyItemRemoved(positions.get(i));

                    }

                } catch (Exception e) {}

            }

        });

    }

    public static boolean isRu() {

        try {

            if (cfg != null) {

                String prefLang = cfg.prefs().getString("max_lang", "auto");

                if ("ru".equals(prefLang)) return true;

                if (prefLang != null && !prefLang.isEmpty() && !"auto".equals(prefLang)) return false;

            }

        } catch (Exception ignore) {}

        try {

            if (LocaleController.getInstance() != null && LocaleController.getInstance().getCurrentLocaleInfo() != null) {

                String shortName = LocaleController.getInstance().getCurrentLocaleInfo().shortName;

                if (shortName != null) {

                    shortName = shortName.toLowerCase();

                    return shortName.startsWith("ru") || shortName.startsWith("be") || shortName.startsWith("uk");

                }

            }

        } catch (Exception ignore) {}

        try {

            String l = java.util.Locale.getDefault().getLanguage();

            if (l != null && (l.startsWith("ru") || l.startsWith("be") || l.startsWith("uk"))) return true;

        } catch (Exception ignore) {}

        return false;

    }

    public static String tr(String ru, String en) {

        return isRu() ? ru : en;

    }

    // ==================== Shared utilities (canonical logic, used by Python side) ====================

    public static long peerDid(Object msg) {
        Object p = msg != null ? gf(msg, "peer_id") : null;
        if (p == null) return 0L;
        try {
            long uid = gl(p, "user_id", 0L);
            if (uid != 0) return uid;
            long cid = gl(p, "chat_id", 0L);
            if (cid != 0) return -cid;
            long chid = gl(p, "channel_id", 0L);
            if (chid != 0) return -chid;
        } catch (Throwable t) {
        }
        return 0L;
    }

    public static String mediaHash(Object msg) {
        Object media = msg != null ? gf(msg, "media") : null;
        if (media == null) return null;
        try {
            Object photo = gf(media, "photo");
            if (photo != null) return "photo_" + gl(photo, "id", 0L);
            Object doc = gf(media, "document");
            if (doc != null) return "doc_" + gl(doc, "id", 0L);
            Object web = gf(media, "webpage");
            if (web != null) return "web_" + gl(web, "id", 0L);
            return "media_" + media.getClass().getSimpleName();
        } catch (Throwable t) {
            return null;
        }
    }

    public static String formatDate(long ts) {
        try {
            return new SimpleDateFormat("dd.MM.yy HH:mm", Locale.getDefault()).format(new Date(ts * 1000L));
        } catch (Throwable t) {
            return "";
        }
    }

    public static int compareVersions(String v1, String v2) {
        try {
            String[] a = v1.trim().split("\\.");
            String[] b = v2.trim().split("\\.");
            int n = Math.max(a.length, b.length);
            for (int i = 0; i < n; i++) {
                int x = i < a.length ? Integer.parseInt(a[i]) : 0;
                int y = i < b.length ? Integer.parseInt(b[i]) : 0;
                if (x != y) return x < y ? -1 : 1;
            }
            return 0;
        } catch (Throwable t) {
            return 0;
        }
    }

    public static String formatSize(long size) {
        if (size < 1024) return size + " B";
        if (size < 1024 * 1024) return (size / 1024) + " KB";
        return String.format(Locale.US, "%.1f MB", size / (1024.0 * 1024.0));
    }

    public static String encodeMessageB64(Object msg) {
        if (!(msg instanceof TLObject)) return null;
        try {
            TLObject tl = (TLObject) msg;
            SerializedData sd = new SerializedData(tl.getObjectSize());
            tl.serializeToStream(sd);
            byte[] data = sd.toByteArray();
            sd.cleanup();
            return Base64.encodeToString(data, Base64.NO_WRAP);
        } catch (Throwable t) {
            return null;
        }
    }

    public static TLObject decodeMessageB64(String raw) {
        if (raw == null || raw.isEmpty()) return null;
        try {
            byte[] data = Base64.decode(raw, Base64.NO_WRAP);
            SerializedData sd = new SerializedData(data);
            Object m = deserializeMsgCompat(sd, sd.readInt32(false));
            sd.cleanup();
            return m instanceof TLObject ? (TLObject) m : null;
        } catch (Throwable t) {
            return null;
        }
    }

    public static int presenceDecaySeconds(int idx) {
        int[] v = {30, 45, 60, 120};
        return (idx >= 0 && idx < v.length) ? v[idx] : 45;
    }

    public static String formatDuration(long sec) {
        if (sec < 60) return sec + "s";
        if (sec < 3600) return (sec / 60) + "m";
        return (sec / 3600) + "h" + ((sec % 3600) / 60) + "m";
    }

    public static void pyShowMessageHistory(final long did, final int mid) {

        AndroidUtilities.runOnUIThread(() -> {

            try {

                BaseFragment last = LaunchActivity.getLastFragment();

                if (last != null) {

                    last.presentFragment(MessageHistoryFragment.newInstance(did, mid));

                }

            } catch (Throwable t) {

                err("pyShowMessageHistory", new Exception(t));

            }

        });

    }

    public static void pyShowMessageHistoryWithRevisions(final long did, final int mid, final String revisionsJson) {

        if (revisionsJson != null && !revisionsJson.isEmpty()) {

            try {

                JSONArray arr = new JSONArray(revisionsJson);

                for (int i = 0; i < arr.length(); i++) {

                    JSONObject obj = arr.getJSONObject(i);

                    int ver = obj.optInt("ver", i);

                    long ts = obj.optLong("timestamp", 0);

                    String text = obj.optString("text", "");

                    String dataB64 = obj.optString("data", "");

                    TLObject m = null;

                    if (!dataB64.isEmpty()) {

                        try {

                            byte[] bytes = Base64.decode(dataB64, Base64.DEFAULT);

                            m = VaultDb.deser(bytes);

                        } catch (Exception ignore) {}

                    }

                    if (m != null) {

                        if (ver == 0) {

                            db.saveOrig(did, mid, m);

                        } else {

                            db.saveVer(did, mid, m);

                        }

                    }

                }

            } catch (Throwable ignore) {}

        }

        pyShowMessageHistory(did, mid);

    }

    public static Config getConfig() {

        return cfg;

    }

    public static VaultDb getDb() {

        return db;

    }

    public static class DeletedIconSpan extends ColoredImageSpan {
        private final Drawable iconDrawable;
        private final int customColor;
        private int lastColor = 0;
        private boolean hasLastColor = false;

        private static Drawable copyDrawable(Drawable d) {
            if (d == null) return null;
            try {
                Drawable.ConstantState cs = d.getConstantState();
                if (cs != null) {
                    return cs.newDrawable().mutate();
                }
            } catch (Throwable ignored) {}
            try {
                return d.mutate();
            } catch (Throwable ignored) {}
            return d;
        }

        public DeletedIconSpan(Drawable drawable, int color) {
            super(copyDrawable(drawable));
            this.iconDrawable = this.drawable != null ? this.drawable : copyDrawable(drawable);
            this.customColor = color;
            this.recolorDrawable = false;
        }

        @Override
        public void draw(Canvas canvas, CharSequence text, int start, int end, float x, int top, int y, int bottom, Paint paint) {
            Drawable d = this.iconDrawable;
            if (d == null) {
                return;
            }
            int size = d.getBounds().width();
            if (size <= 0) {
                size = Math.max(AndroidUtilities.dp(12), Math.round(paint != null ? paint.getTextSize() : AndroidUtilities.dp(13)));
                d.setBounds(0, 0, size, size);
            }
            int lineHeight = bottom - top;
            int transY = top + (lineHeight - size) / 2;

            int baseColor = (this.customColor != 0)
                    ? ((this.customColor & 0x00FFFFFF) | 0xFF000000)
                    : (paint != null ? paint.getColor() : 0xFFFFFFFF);
            int targetColor = (baseColor & 0x00FFFFFF) | 0xFF000000;
            int targetAlpha = paint != null ? paint.getAlpha() : 255;

            if (!this.hasLastColor || this.lastColor != targetColor) {
                this.lastColor = targetColor;
                this.hasLastColor = true;
                try {
                    d.setColorFilter(new PorterDuffColorFilter(targetColor, PorterDuff.Mode.SRC_IN));
                } catch (Throwable ignored) {}
            }
            try {
                d.setAlpha(targetAlpha);
            } catch (Throwable ignored) {}

            canvas.save();
            canvas.translate(x + this.translateX, transY + this.translateY);
            d.draw(canvas);
            canvas.restore();
        }
    }

    public static class TrashIconDrawable extends Drawable {
        private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        private int alpha = 255;
        private ColorFilter colorFilter;

        public TrashIconDrawable() {
            this(0xFFFFFFFF);
        }

        public TrashIconDrawable(int color) {
            this.paint.setStyle(Paint.Style.STROKE);
            this.paint.setStrokeCap(Paint.Cap.ROUND);
            this.paint.setStrokeJoin(Paint.Join.ROUND);
            this.paint.setColor(color != 0 ? color : 0xFFFFFFFF);
            setBounds(0, 0, AndroidUtilities.dp(14), AndroidUtilities.dp(14));
        }

        @Override
        public void draw(Canvas canvas) {
            Rect b = getBounds();
            float w = b.width();
            float h = b.height();
            if (w <= 0 || h <= 0) {
                w = AndroidUtilities.dp(14);
                h = AndroidUtilities.dp(14);
            }
            float s = Math.min(w, h);
            if (s <= 0) return;
            float left = b.left + (w - s) * 0.5f;
            float top = b.top + (h - s) * 0.5f;
            float scale = s / 24.0f;

            this.paint.setStrokeWidth(Math.max(1.5f, 1.8f * scale));

            canvas.drawLine(left + 4.0f * scale, top + 6.5f * scale, left + 20.0f * scale, top + 6.5f * scale, this.paint);

            Path handle = new Path();
            handle.moveTo(left + 9.5f * scale, top + 6.5f * scale);
            handle.lineTo(left + 9.5f * scale, top + 3.5f * scale);
            handle.lineTo(left + 14.5f * scale, top + 3.5f * scale);
            handle.lineTo(left + 14.5f * scale, top + 6.5f * scale);
            canvas.drawPath(handle, this.paint);

            Path body = new Path();
            body.moveTo(left + 6.0f * scale, top + 6.5f * scale);
            body.lineTo(left + 7.5f * scale, top + 19.0f * scale);
            body.quadTo(left + 7.7f * scale, top + 21.0f * scale, left + 9.5f * scale, top + 21.0f * scale);
            body.lineTo(left + 14.5f * scale, top + 21.0f * scale);
            body.quadTo(left + 16.3f * scale, top + 21.0f * scale, left + 16.5f * scale, top + 19.0f * scale);
            body.lineTo(left + 18.0f * scale, top + 6.5f * scale);
            canvas.drawPath(body, this.paint);

            canvas.drawLine(left + 10.2f * scale, top + 10.0f * scale, left + 10.2f * scale, top + 17.5f * scale, this.paint);
            canvas.drawLine(left + 13.8f * scale, top + 10.0f * scale, left + 13.8f * scale, top + 17.5f * scale, this.paint);
        }

        @Override
        public void setAlpha(int alpha) {
            this.alpha = alpha;
            this.paint.setAlpha(alpha);
            invalidateSelf();
        }

        @Override
        public void setColorFilter(ColorFilter colorFilter) {
            this.colorFilter = colorFilter;
            this.paint.setColorFilter(colorFilter);
            invalidateSelf();
        }

        @Override
        public int getOpacity() {
            return android.graphics.PixelFormat.TRANSLUCENT;
        }

        @Override
        public int getIntrinsicWidth() {
            return AndroidUtilities.dp(14);
        }

        @Override
        public int getIntrinsicHeight() {
            return AndroidUtilities.dp(14);
        }

        @Override
        public Drawable mutate() {
            TrashIconDrawable d = new TrashIconDrawable(this.paint.getColor());
            d.setBounds(getBounds());
            d.setAlpha(this.alpha);
            d.setColorFilter(this.colorFilter);
            return d;
        }
    }

    public static synchronized void initDelIcon() {

        if (delIcon != null && !(delIcon instanceof TrashIconDrawable)) {

            return;

        }

        Context context = ApplicationLoader.applicationContext;

        if (context == null) {

            return;

        }

        String[] names = new String[]{"msg_delete_filled", "msg_delete", "msg_delete_auto", "delete"};

        String[] pkgs = new String[]{context.getPackageName(), "org.telegram.messenger", "com.exteragram.messenger", "com.radolyn.ayugram"};

        for (String name : names) {

            for (String pkg : pkgs) {

                if (pkg == null) continue;

                try {

                    int id = context.getResources().getIdentifier(name, "drawable", pkg);

                    if (id != 0) {

                        Drawable d = ContextCompat.getDrawable(context, id);

                        if (d != null) {

                            delIcon = d.mutate();

                            delIcon.setBounds(0, 0, delIcon.getIntrinsicWidth(), delIcon.getIntrinsicHeight());

                            return;

                        }

                    }

                } catch (Throwable ignored) {}

            }

        }

        try {

            Field f = CLS_R_DRAWABLE.getField("msg_delete_filled");

            int id = f.getInt(null);

            if (id != 0) {

                Drawable d = ContextCompat.getDrawable(context, id);

                if (d != null) {

                    delIcon = d.mutate();

                    delIcon.setBounds(0, 0, delIcon.getIntrinsicWidth(), delIcon.getIntrinsicHeight());

                    return;

                }

            }

        } catch (Throwable ignored) {}

        try {

            Field f = CLS_R_DRAWABLE.getField("msg_delete");

            int id = f.getInt(null);

            if (id != 0) {

                Drawable d = ContextCompat.getDrawable(context, id);

                if (d != null) {

                    delIcon = d.mutate();

                    delIcon.setBounds(0, 0, delIcon.getIntrinsicWidth(), delIcon.getIntrinsicHeight());

                    return;

                }

            }

        } catch (Throwable ignored) {}

        try {

            Drawable d = ContextCompat.getDrawable(context, resDrawable("msg_delete_filled"));

            if (d != null) {

                delIcon = d.mutate();

                delIcon.setBounds(0, 0, delIcon.getIntrinsicWidth(), delIcon.getIntrinsicHeight());

                return;

            }

        } catch (Throwable ignored) {}

        try {

            Drawable d = ContextCompat.getDrawable(context, resDrawable("msg_delete"));

            if (d != null) {

                delIcon = d.mutate();

                delIcon.setBounds(0, 0, delIcon.getIntrinsicWidth(), delIcon.getIntrinsicHeight());

                return;

            }

        } catch (Throwable ignored) {}

        if (delIcon == null) {
            delIcon = new TrashIconDrawable();
        }
    }

    public static Drawable getDeletedIcon() {

        if (delIcon == null) {

            initDelIcon();

        }

        if (delIcon != null) {

            try {

                Drawable.ConstantState cs = delIcon.getConstantState();

                if (cs != null) {

                    Drawable d = cs.newDrawable().mutate();

                    d.setBounds(0, 0, d.getIntrinsicWidth(), d.getIntrinsicHeight());

                    return d;

                }

            } catch (Throwable ignored) {}

            return delIcon.mutate();

        }

        return new TrashIconDrawable();

    }

    public static boolean isGhost() {

        return cfg != null && cfg.isGhost();

    }

    public static void sendOffline() {

        try {

            Object updatestatus = newInst(CLS_REQ_ACC_UPDATE_STATUS);
            if (updatestatus instanceof TLObject) {
                sf(updatestatus, "offline", Boolean.TRUE);
                sendTL((TLObject) updatestatus);
            }

            lastOffline = System.currentTimeMillis();

        } catch (Exception e) {

        }

    }

    

    public static void setPremium(Object obj, boolean z) {

        if (obj == null) {

            return;

        }

        if (isInst(obj, CLS_USER)) {

            Object u = obj;

            sf(u, "premium", Boolean.valueOf(z));

            int fl = gi(u, "flags", 0);
            sf(u, "flags", Integer.valueOf(z ? (fl | 536870912) : (fl & (-536870913))));

            int fl2 = gi(u, "flags2", 0);
            sf(u, "flags2", Integer.valueOf(z ? (fl2 | 1) : (fl2 & (-2))));

            if (z) {

                try {

                    Field f = findField(u.getClass(), "collectible_id");

                    if (f != null && f.getLong(u) == 0L) {

                        f.setLong(u, 1L);

                    }

                } catch (Exception ignored) {}

            }

            return;

        }

        try {

            sf(obj, "premium", Boolean.valueOf(z));

        } catch (Exception e) {

        }

        try {

            Field declaredField = findField(obj.getClass(), "flags");

            if (declaredField != null) {

                int i = declaredField.getInt(obj);

                declaredField.setInt(obj, z ? i | 536870912 : i & (-536870913));

            }

        } catch (Exception e2) {

        }

        try {

            Field declaredField2 = findField(obj.getClass(), "flags2");

            if (declaredField2 != null) {

                int i2 = declaredField2.getInt(obj);

                declaredField2.setInt(obj, z ? i2 | 1 : i2 & (-2));

            }

        } catch (Exception e3) {

        }

        if (z) {

            try {

                Field declaredField3 = findField(obj.getClass(), "collectible_id");

                if (declaredField3 != null) {

                    long val = declaredField3.getLong(obj);

                    if (val == 0) {

                        declaredField3.setLong(obj, 1);

                    }

                }

            } catch (Exception e4) {

            }

        }

    }

    private static void updateKeepAlive() {

        if (cfg == null) {

            return;

        }

        if (cfg.b("keep_app_alive", false)) {

            startKeepAlive();

        } else {

            stopKeepAlive();

        }

    }

    private static void startKeepAlive() {

        try {

            if (keepLock == null) {

                keepLock = ((PowerManager) ApplicationLoader.applicationContext.getSystemService("power")).newWakeLock(1, "MAX:KeepAlive");

                keepLock.setReferenceCounted(false);

            }

            if (!keepLock.isHeld()) {

                keepLock.acquire();

            }

        } catch (Exception e) {

        }

        if (H != null) {

            H.removeCallbacks(keepTick);

            H.postDelayed(keepTick, 2000L);

        }

    }

    private static void stopKeepAlive() {

        try {

            if (keepLock != null && keepLock.isHeld()) {

                keepLock.release();

            }

        } catch (Exception e) {

        }

        if (H != null) {

            H.removeCallbacks(keepTick);

        }

    }

    private static void snapshotRealPremiumUsers() {
        int maxAcc = Math.min(4, UserConfig.MAX_ACCOUNT_COUNT);
        for (int i = 0; i < maxAcc; i++) {
            try {
                UserConfig uc = UserConfig.getInstance(i);
                if (uc != null && uc.isClientActivated()) {
                    long uid = uc.getClientUserId();
                    Object cu = getCurrentUserCompat(uc);
                    if (cu != null && gb(cu, "premium", false) && !fakedPremiumUsers.contains(Long.valueOf(uid))) {
                        realPremiumUsers.add(Long.valueOf(uid));
                    }
                }
            } catch (Throwable ignored) {}
        }
    }

    private static void applyLocalPremium() {

        for (int i = 0; i < 16; i++) {

            try {

                UserConfig userConfig = UserConfig.getInstance(i);

                if (userConfig != null && userConfig.isClientActivated()) {

                    long clientUserId = userConfig.getClientUserId();

                    Object currentUser = getCurrentUserCompat(userConfig);

                    if (currentUser != null) {

                        if (gb(currentUser, "premium", false) && !fakedPremiumUsers.contains(Long.valueOf(clientUserId))) {

                            realPremiumUsers.add(Long.valueOf(clientUserId));

                        } else if (!realPremiumUsers.contains(Long.valueOf(clientUserId))) {

                            fakedPremiumUsers.add(Long.valueOf(clientUserId));

                        }

                        setPremium(currentUser, true);

                    }

                    try {

                        Object user = getUserCompat(MessagesController.getInstance(i), clientUserId);

                        if (user != null) {

                            setPremium(user, true);

                        }

                    } catch (Exception e) {

                    }

                }

            } catch (Exception e2) {

            }

        }

        try {

            notifyPremiumChanged();

        } catch (Exception e3) {

        }

    }

    private static void notifyPremiumChanged() {

        for (int i = 0; i < 16; i++) {

            try {

                UserConfig userConfig = UserConfig.getInstance(i);

                if (userConfig == null || !userConfig.isClientActivated()) {

                    continue;

                }

                NotificationCenter nc = NotificationCenter.getInstance(i);

                if (nc == null) {

                    continue;

                }

                nc.postNotificationName(NotificationCenter.updateInterfaces, Integer.valueOf(3));

                try {

                    Object currentUser = getCurrentUserCompat(userConfig);

                    if (currentUser != null) {

                        nc.postNotificationName(NotificationCenter.userEmojiStatusUpdated, currentUser);

                    }

                } catch (Exception e) {

                }

            } catch (Exception e2) {

            }

        }

    }

    private static void startPresenceLoop() {

        if (H == null) {

            return;

        }

        H.removeCallbacks(presenceTick);

        H.postDelayed(presenceTick, 5000L);

    }

    private static void startVaultCleanupLoop() {

        // Periodic cleanup of stale vault entries (messages that no longer exist in storage).

        // Runs once daily to avoid excessive I/O.

        new Thread(new Runnable() {

            @Override

            public void run() {

                try {

                    Thread.sleep(60000L); // Wait 1 minute after startup before first run

                } catch (InterruptedException e) {

                    return;

                }

                while (loaded) {

                    try {

                        purgeStaleVaultEntries();

                    } catch (Exception e) {

                        err("vaultCleanup", e);

                    }

                    try {

                        Thread.sleep(86400000L); // 24 hours

                    } catch (InterruptedException e) {

                        break;

                    }

                }

            }

        }, "VaultCleanup").start();

    }

    private static void purgeStaleVaultEntries() {

        // Ранее здесь был N+1: по одному MessagesStorage.getMessage на каждую

        // сохранённую удалёнку — тысячи последовательных запросов к базе

        // Telegram блокировали её же соединение, из-за чего медленно грузились

        // чаты после старта. Логика была и бесполезна (для записей deleted_keys

        // проверка !isRem всегда ложна). Хранилище чистится только явными

        // действиями пользователя (очистка/удаление), записи с mid<=0 — в loadKeys.

    }

    static void sendTL(TLObject tLObject) {

        try {

            sendReqCompat(ConnectionsManager.getInstance(UserConfig.selectedAccount), tLObject, null);

        } catch (Throwable e) {

        }

    }

    static Object lambda$sendTL$3(Object obj, Method method, Object[] objArr) throws Throwable {

        return null;

    }

    public static void toggleGhost() {

        boolean b = cfg.b("ghost_mode", false);

        cfg.set("ghost_mode", !b);

        if (!b) {

            sendOffline();

        }

        if (hm != null) {

            hm.ensureDynamicHooks();

        }

    }

    public static void markMyDel(final ArrayList<Integer> arrayList, long j) {

        if (arrayList == null) {

            return;

        }

        Iterator<Integer> it = arrayList.iterator();

        while (it.hasNext()) {

            int mid = it.next().intValue();

            myDelMids.add(j + ":" + mid);

        }

        if (H != null) {

            H.postDelayed(new Runnable() {

                @Override // java.lang.Runnable

                public final void run() {

                    Main.lambda$markMyDel$4(arrayList, j);

                }

            }, 5000L);

        }

    }

    static void lambda$markMyDel$4(ArrayList arrayList, long j) {

        Iterator it = arrayList.iterator();

        while (it.hasNext()) {

            int mid = ((Integer) it.next()).intValue();

            myDelMids.remove(j + ":" + mid);

        }

    }

    public static void markMyDelWithOut(final ArrayList<Integer> arrayList, long j) {

        if (arrayList == null) {

            return;

        }

        final long otherForm = j < 0 ? -j : (j > 0 ? -j : 0);

        Iterator<Integer> it = arrayList.iterator();

        while (it.hasNext()) {

            int intValue = it.next().intValue();

            long j2 = intValue;

            myDelMids.add(j + ":" + j2);

            myOutMids.add(Long.valueOf(j2));

            if (otherForm != 0) {

                myDelMids.add(otherForm + ":" + j2);

            }

        }

        if (H != null) {

            final long dialogId = j;

            H.postDelayed(new Runnable() {

                @Override // java.lang.Runnable

                public final void run() {

                    Main.lambda$markMyDelWithOut$5(arrayList, dialogId);

                }

            }, 30000L);

        }

    }

    static void lambda$markMyDelWithOut$5(ArrayList arrayList, long j) {

        final long otherForm = j < 0 ? -j : (j > 0 ? -j : 0);

        Iterator it = arrayList.iterator();

        while (it.hasNext()) {

            int mid = ((Integer) it.next()).intValue();

            myDelMids.remove(j + ":" + mid);

            if (otherForm != 0) {

                myDelMids.remove(otherForm + ":" + mid);

            }

            myOutMids.remove(Long.valueOf(mid));

        }

    }

    public static boolean isMyDel(long j, int i) {

        if (myDelMids.contains(j + ":" + i)) return true;

        if (j != 0 && myDelMids.contains((-j) + ":" + i)) return true;

        return myOutMids.contains(Long.valueOf(i));

    }

    // Fallback for cases where dialog ID is not available (e.g., batch updates).

    // Checks if the message ID exists in myDelMids for ANY dialog.

    // Less precise but handles edge cases where did is unknown.

    public static boolean isMyDelAny(int i) {

        for (String key : myDelMids) {

            if (key.endsWith(":" + i)) {

                return true;

            }

        }

        return false;

    }

    public static boolean isMyOutDel(int i) {

        return myOutMids.contains(Long.valueOf(i));

    }

    public static void sendRead(long j, int i) {

        Object chat;

        try {

            MessagesController messagesController = MessagesController.getInstance(UserConfig.selectedAccount);

            if (i <= 0) {

                i = 999999999;

            }

            pendingReadDialogs.put(Long.valueOf(j), Integer.valueOf(i));

            if (j < 0 && (chat = getChatCompat(messagesController, -j)) != null && chatIsChannel(chat)) {

                Object tL_channels_readHistory = newInst(CLS_REQ_CH_READ_HISTORY);

                if (tL_channels_readHistory instanceof TLObject) {

                    sf(tL_channels_readHistory, "channel", getInputChannelCompat(chat));

                    sf(tL_channels_readHistory, "max_id", Integer.valueOf(i));

                    sendTL((TLObject) tL_channels_readHistory);

                }

                return;

            }

            TLObject newReadHistory = newReadHistory();

            if (newReadHistory != null) {

                sf(newReadHistory, "peer", getInputPeerCompat(messagesController, j));

                sf(newReadHistory, "max_id", Integer.valueOf(i));

                sendTL(newReadHistory);

            }

        } catch (Exception e) {

            err("sendRead", e);

        }

    }

    private static TLObject newReadHistory() {
        Object o = newInst(CLS_REQ_MSG_READ_HISTORY);
        return o instanceof TLObject ? (TLObject) o : null;
    }

    public static void refreshCells() {

        refreshCellsForMids(null);

    }

    public static void refreshCellsForMids(final ArrayList<Integer> arrayList) {

        Runnable runnable = new Runnable() {

            @Override // java.lang.Runnable

            public final void run() {

                Main.lambda$refreshCellsForMids$6(arrayList);

            }

        };

        if (H != null) {

            H.postDelayed(runnable, 100L);

        }

    }

    public static void refreshCellsForMidsNow(final ArrayList<Integer> arrayList) {

        Runnable runnable = new Runnable() {

            @Override

            public final void run() {

                Main.lambda$refreshCellsForMids$6(arrayList);

            }

        };

        if (H != null) {

            H.post(runnable);

        } else {

            runnable.run();

        }

    }

    public static void forceUpdateViews(final int currentAccount, final long did, final Collection<Integer> mids) {
        if (mids == null || mids.isEmpty()) {
            return;
        }
        final ArrayList<Integer> midsList = new ArrayList<>(mids);
        AndroidUtilities.runOnUIThread(new Runnable() {
            @Override
            public void run() {
                try {
                    org.telegram.ui.ActionBar.BaseFragment lastFragment = LaunchActivity.getLastFragment();
                    if (!(lastFragment instanceof ChatActivity)) {
                        return;
                    }
                    ChatActivity activity = (ChatActivity) lastFragment;
                    if (activity.getCurrentAccount() != currentAccount || activity.getDialogId() != did) {
                        return;
                    }
                    RecyclerListView chatListView = activity.getChatListView();
                    if (chatListView == null) {
                        return;
                    }
                    androidx.recyclerview.widget.RecyclerView.Adapter<?> adapter = chatListView.getAdapter();
                    if (adapter == null) {
                        return;
                    }
                    HashSet<Integer> midSet = new HashSet<>(midsList);
                    int count = chatListView.getChildCount();
                    for (int i = 0; i < count; i++) {
                        View view = chatListView.getChildAt(i);
                        if (view instanceof ChatMessageCell) {
                            ChatMessageCell cell = (ChatMessageCell) view;
                            MessageObject mo = cell.getMessageObject();
                            if (mo != null && midSet.contains(Integer.valueOf(mo.getId()))) {
                                mo.deleted = false;
                                mo.forceUpdate = true;
                                try {
                                    cell.forceResetMessageObject();
                                } catch (Throwable ignored) {}
                                try {
                                    cell.setMessageObject(mo, cell.getCurrentMessagesGroup(), false, false, false);
                                } catch (Throwable ignored) {}
                                float a = (Main.cfg.b("del_show_opacity", true) && isDeletedMsg(mo)) ? HookManager.delOp() : 1.0f;
                                try {
                                    if (cell.getTransitionAlpha() != a) {
                                        cell.setTransitionAlpha(a);
                                    }
                                } catch (Throwable ignored) {}
                                try {
                                    if (cell.getAlpha() != a) {
                                        cell.setAlpha(a);
                                    }
                                } catch (Throwable ignored) {}
                                adapter.notifyItemChanged(chatListView.getChildAdapterPosition(cell));
                                try {
                                    cell.relayout();
                                } catch (Throwable ignored) {}
                                cell.requestLayout();
                                cell.invalidate();
                            }
                        }
                    }
                } catch (Throwable t) {
                    Main.err("forceUpdateViews", new Exception(t));
                }
            }
        });
    }

    static void lambda$refreshCellsForMids$6(ArrayList arrayList) {

        ViewGroup chatListView;

        HashSet hashSet;

        ChatMessageCell chatMessageCell;

        MessageObject messageObject = null;

        Object obj;

        try {

            ChatActivity lastFragment = (ChatActivity) LaunchActivity.getLastFragment();

            if ((lastFragment instanceof ChatActivity) && (chatListView = lastFragment.getChatListView()) != null) {

                ViewGroup viewGroup = chatListView;

                if (arrayList != null && !arrayList.isEmpty()) {

                    hashSet = new HashSet(arrayList);

                } else {

                    hashSet = null;

                }

                for (int i = 0; i < viewGroup.getChildCount(); i++) {

                    View childView = viewGroup.getChildAt(i);

                    ChatMessageCell childAt = (childView instanceof ChatMessageCell) ? (ChatMessageCell) childView : null;

                    if (childAt != null && (messageObject = childAt.getMessageObject()) != null && (hashSet == null || hashSet.contains(Integer.valueOf(messageObject.getId())))) {
                        try {
                            if (isDeletedMsg(messageObject)) {
                                messageObject.deleted = false;
                            }
                            try {
                                childAt.forceResetMessageObject();
                            } catch (Throwable ignored) {}
                            float alpha = (Main.cfg.b("del_show_opacity", true) && isDeletedMsg(messageObject)) ? HookManager.delOp() : 1.0f;
                            try { childAt.setTransitionAlpha(alpha); } catch (Throwable ignored) {}
                            try { childAt.setAlpha(alpha); } catch (Throwable ignored) {}
                            if (chatListView instanceof RecyclerListView) {
                                RecyclerListView rlv = (RecyclerListView) chatListView;
                                RecyclerView.Adapter<?> adapter = rlv.getAdapter();
                                if (adapter != null) {
                                    int pos = rlv.getChildAdapterPosition(childAt);
                                    if (pos >= 0) {
                                        adapter.notifyItemChanged(pos);
                                    }
                                }
                            }
                            try {
                                childAt.relayout();
                            } catch (Throwable ignored) {}
                            childAt.requestLayout();
                            childAt.invalidate();
                        } catch (Throwable t) {
                            try {
                                childAt.invalidate();
                            } catch (Throwable ignored) {}
                        }
                    }

                }

            }

        } catch (Exception e5) {

        }

    }

    private static void cleanupAds() {

        boolean hideAds = cfg == null || cfg.b("hide_ads", true);

        boolean hideFeedAds = cfg == null || cfg.b("hide_feed_ads", true);

        Class<?> feedAdCtrlCls = null;

        if (hideFeedAds) {

            try {

                feedAdCtrlCls = Class.forName("com.exteragram.messenger.feed.ads.FeedAdController");

            } catch (Throwable ignored) {}

        }

        for (int i = 0; i < UserConfig.MAX_ACCOUNT_COUNT; i++) {

            try {

                UserConfig uc = UserConfig.getInstance(i);

                if (uc == null || !uc.isClientActivated()) {

                    continue;

                }

                if (hideAds) {

                    MessagesController messagesController = MessagesController.getInstance(i);

                    if (messagesController != null) {

                        sf(messagesController, "promoDialog", null);

                        sf(messagesController, "promoDialogId", 0L);

                        sf(messagesController, "promoDialogType", 0);

                    }

                }

                if (feedAdCtrlCls != null) {

                    try {

                        Object inst = feedAdCtrlCls.getMethod("getInstance", Integer.TYPE).invoke(null, Integer.valueOf(i));

                        if (inst != null) {

                            sf(inst, "eligibleAds", new ArrayList<>());

                        }

                    } catch (Throwable ignored) {}

                }

            } catch (Exception e) {

            }

        }

    }

    private static void revertPremium() {

        Object currentUser;

        for (int i = 0; i < 16; i++) {

            try {

                UserConfig userConfig = UserConfig.getInstance(i);

                if (userConfig != null && userConfig.isClientActivated()) {

                    long clientUserId = userConfig.getClientUserId();

                    if (realPremiumUsers.contains(Long.valueOf(clientUserId))) {

                        continue;

                    }

                    if ((currentUser = getCurrentUserCompat(userConfig)) != null) {

                        setPremium(currentUser, false);

                    }

                    try {

                        Object user = getUserCompat(MessagesController.getInstance(i), clientUserId);

                        if (user != null) {

                            setPremium(user, false);

                        }

                    } catch (Exception ignored) {}

                }

            } catch (Exception e) {

            }

        }

        notifyPremiumChanged();

    }

    static void ui(Runnable runnable) {

        if (H != null) {

            if (Looper.myLooper() == Looper.getMainLooper()) {

                runnable.run();

            } else {

                H.post(runnable);

            }

        }

    }

    static void err(String str, Exception exc) {

        Log.e(TAG, "[" + str + "] " + exc.getMessage(), exc);

    }

    static boolean isBotDialog(long dialogId) {

        if (dialogId <= 0) return false;

        try {

            Object user = getUserCompat(MessagesController.getInstance(UserConfig.selectedAccount), dialogId);

            return user != null && gb(user, "bot", false);

        } catch (Exception e) {

            return false;

        }

    }

    

    public static void openDeletedMessages(final ChatActivity chatActivity) {
        if (chatActivity == null || db == null) return;
        try {
            final long j = chatActivity.getDialogId();
            if (j == 0) return;
            AndroidUtilities.runOnUIThread(() -> {
                try {
                    DeletedMessagesFragment fragment = DeletedMessagesFragment.newInstance(j);
                    boolean presented = chatActivity.presentFragment(fragment);
                    if (!presented) {
                        BaseFragment last = LaunchActivity.getLastFragment();
                        if (last != null && last != chatActivity) {
                            last.presentFragment(fragment);
                        }
                    }
                } catch (Throwable t) {
                    err("openDeletedMessages_ui", new Exception(t));
                }
            });
        } catch (Throwable t) {
            err("openDeletedMessages", new Exception(t));
        }
    }

    public static void openEditedMessages(final ChatActivity chatActivity) {
        if (chatActivity == null || db == null) return;
        try {
            final long j = chatActivity.getDialogId();
            if (j == 0) return;
            AndroidUtilities.runOnUIThread(() -> {
                try {
                    EditedMessagesFragment fragment = EditedMessagesFragment.newInstance(j);
                    boolean presented = chatActivity.presentFragment(fragment);
                    if (!presented) {
                        BaseFragment last = LaunchActivity.getLastFragment();
                        if (last != null && last != chatActivity) {
                            last.presentFragment(fragment);
                        }
                    }
                } catch (Throwable t) {
                    err("openEditedMessages_ui", new Exception(t));
                }
            });
        } catch (Throwable t) {
            err("openEditedMessages", new Exception(t));
        }
    }

    public static class EditedSummary {
        public final long did;
        public final int mid;
        public final int count;
        public final long lastDate;
        public final TLObject lastMsg;
        public final String prevText;

        public EditedSummary(long did, int mid, int count, long lastDate, TLObject lastMsg, String prevText) {
            this.did = did;
            this.mid = mid;
            this.count = count;
            this.lastDate = lastDate;
            this.lastMsg = lastMsg;
            this.prevText = prevText != null ? prevText : "";
        }
    }

    public static class EditedMessagesFragment extends BaseFragment {
        private long did;
        private Object currentUser;
        private Object currentChat;
        private SizeNotifierFrameLayout contentView;
        private RecyclerListView chatListView;
        private TextView emptyView;
        private Theme.ResourcesProvider resourcesProvider;
        private final ArrayList<MessageObject> rows = new ArrayList<>();
        private final ArrayList<long[]> rowMeta = new ArrayList<>(); // {did, mid} for non-header rows

        public EditedMessagesFragment() {
            super();
        }

        public EditedMessagesFragment(Bundle args) {
            super(args);
        }

        public static EditedMessagesFragment newInstance(long did) {
            Bundle b = new Bundle();
            b.putLong("did", did);
            EditedMessagesFragment f = new EditedMessagesFragment(b);
            f.did = did;
            return f;
        }

        @Override
        public boolean onFragmentCreate() {
            if (this.did == 0 && getArguments() != null) {
                this.did = getArguments().getLong("did", 0L);
            }
            if (this.did != 0) {
                MessagesController mc = MessagesController.getInstance(getCurrentAccount());
                if (this.did > 0) {
                    currentUser = getUserCompat(mc, this.did);
                } else {
                    currentChat = getChatCompat(mc, -this.did);
                }
            }
            return super.onFragmentCreate();
        }

        private MessageObject createHeaderObj(String title, int date) {
            Object dateMsg = newInst(CLS_TL_MESSAGE);
            sf(dateMsg, "message", title);
            sf(dateMsg, "id", Integer.valueOf(0));
            sf(dateMsg, "date", Integer.valueOf(date));
            MessageObject dateObject = newMessageObjectCompat(getCurrentAccount(), dateMsg, false, false);
            if (dateObject != null) {
                dateObject.type = 10;
                setDateContentType(dateObject);
                dateObject.isDateObject = true;
            }
            return dateObject;
        }

        @Override
        public View createView(final Context ctx) {
            hasOwnBackground = true;
            Theme.createChatResources(ctx, false);
            resourcesProvider = getResourceProvider();
            final M3Palette pal = M3Palette.resolve(ctx);

            if (actionBar == null) {
                actionBar = createActionBar(ctx);
            }
            if (actionBar != null) {
                actionBar.setAddToContainer(false);
                actionBar.setOccupyStatusBar(!AndroidUtilities.isTablet());
                actionBar.setBackButtonDrawable(new BackDrawable(false));
                actionBar.setAllowOverlayTitle(false);
                styleActionBarM3(actionBar, pal);
                actionBar.setActionBarMenuOnItemClick(new ActionBar.ActionBarMenuOnItemClick() {
                    @Override
                    public void onItemClick(int id) {
                        if (id == -1) finishFragment();
                    }
                });
                String titleText = currentChat != null ? gs(currentChat, "title")
                        : (currentUser != null ? ContactsController.formatName(gs(currentUser, "first_name"), gs(currentUser, "last_name"))
                        : Main.tr("Изменённые сообщения", "Edited messages"));
                actionBar.setTitle(titleText);
                actionBar.setSubtitle(Main.tr("Изменённые сообщения", "Edited messages"));
            }

            contentView = new SizeNotifierFrameLayout(ctx);
            contentView.setOccupyStatusBar(!AndroidUtilities.isTablet());
            contentView.setBackgroundImage(Theme.getCachedWallpaper(), Theme.isWallpaperMotion());

            int topInset = ActionBar.getCurrentActionBarHeight() + (actionBar != null && actionBar.getOccupyStatusBar() ? AndroidUtilities.statusBarHeight : 0);
            int bottomInset = AndroidUtilities.dp(24) + getNavBarInset(ctx);

            chatListView = new RecyclerListView(ctx, resourcesProvider);
            chatListView.setClipChildren(false);
            chatListView.setClipToPadding(false);
            chatListView.setPadding(0, AndroidUtilities.dp(8) + topInset, 0, bottomInset);
            chatListView.setLayoutManager(new LinearLayoutManager(ctx));
            chatListView.setItemAnimator(null);

            final RecyclerView.Adapter adapter = new RecyclerView.Adapter() {
                @Override
                public int getItemCount() {
                    return rows.size();
                }

                @Override
                public int getItemViewType(int position) {
                    return rows.get(position).isDateObject ? 1 : 0;
                }

                @Override
                public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
                    if (viewType == 1) {
                        org.telegram.ui.Cells.ChatActionCell actionCell = new org.telegram.ui.Cells.ChatActionCell(ctx, false, resourcesProvider);
                        actionCell.setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
                        return new RecyclerListView.Holder(actionCell);
                    }
                    ChatMessageCell cell = new ChatMessageCell(ctx, getCurrentAccount(), false, null, resourcesProvider);
                    cell.isChat = did < 0;
                    cell.setFullyDraw(true);
                    cell.setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
                    return new RecyclerListView.Holder(cell);
                }

                @Override
                public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
                    MessageObject current = rows.get(position);
                    if (current.isDateObject) {
                        org.telegram.ui.Cells.ChatActionCell actionCell = (org.telegram.ui.Cells.ChatActionCell) holder.itemView;
                        actionCell.setMessageObject(current);
                        actionCell.setAlpha(1.0f);
                        return;
                    }
                    ((ChatMessageCell) holder.itemView).setMessageObject(current, null, false, false, false);
                }
            };
            chatListView.setAdapter(adapter);
            chatListView.setOnItemClickListener((view, position) -> {
                if (position >= 0 && position < rowMeta.size()) {
                    long[] meta = rowMeta.get(position);
                    if (meta != null && meta[1] > 0) {
                        presentFragment(MessageHistoryFragment.newInstance(meta[0], (int) meta[1]));
                    }
                }
            });
            contentView.addView(chatListView, LayoutHelper.createFrame(-1, -1.0f));

            emptyView = new TextView(ctx);
            emptyView.setText(tr("Нет сохранённых изменений", "No saved edits"));
            emptyView.setTextColor(pal.onSurfaceVariant);
            emptyView.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 15);
            emptyView.setTypeface(AndroidUtilities.getTypeface("fonts/rmedium.ttf"));
            emptyView.setGravity(Gravity.CENTER);
            emptyView.setPadding(AndroidUtilities.dp(24), AndroidUtilities.dp(14), AndroidUtilities.dp(24), AndroidUtilities.dp(14));
            emptyView.setBackground(createM3Shape(pal.surfaceContainer, 24, 24, 0));
            emptyView.setVisibility(View.GONE);
            contentView.addView(emptyView, LayoutHelper.createFrame(-2, -2, Gravity.CENTER, 24, 0, 24, 0));

            if (actionBar != null) {
                contentView.addView(actionBar);
            }

            if (db != null) {
                final int acc = getCurrentAccount();
                db.postToDbThread(() -> {
                    final ArrayList<EditedSummary> loaded = db.listEditedMessagesForDialog(did);
                    final ArrayList<MessageObject> builtRows = new ArrayList<>();
                    final ArrayList<long[]> builtMeta = new ArrayList<>();
                    SimpleDateFormat df = new SimpleDateFormat("d MMMM, HH:mm", Locale.getDefault());
                    for (EditedSummary es : loaded) {
                        if (es.lastMsg == null) continue;
                        int sec = es.lastDate > 10000000000L ? (int) (es.lastDate / 1000L) : (int) es.lastDate;
                        String header = tr("Правок: ", "Edits: ") + es.count;
                        if (sec > 0) {
                            header = header + " · " + df.format(new Date(((long) sec) * 1000L));
                        }
                        MessageObject mo = newMessageObjectCompat(acc, es.lastMsg, false, false);
                        String curTextRaw = gs(es.lastMsg, "message");
                        String curText = curTextRaw != null ? curTextRaw : "";
                        if (!es.prevText.isEmpty() && !es.prevText.equals(curText) && (mo.caption == null || TextUtils.isEmpty(mo.caption))) {
                            try {
                                SpannableStringBuilder diff = HistoryAdapter.buildDiffSpannable(es.prevText, curText);
                                if (diff != null) {
                                    mo.messageText = diff;
                                    generateLayoutCompat(mo);
                                }
                            } catch (Throwable ignored) {}
                        }
                        builtRows.add(createHeaderObj(header, sec));
                        builtMeta.add(null);
                        builtRows.add(mo);
                        builtMeta.add(new long[]{es.did, es.mid});
                    }
                    AndroidUtilities.runOnUIThread(() -> {
                        rows.clear();
                        rowMeta.clear();
                        rows.addAll(builtRows);
                        rowMeta.addAll(builtMeta);
                        adapter.notifyDataSetChanged();
                        emptyView.setVisibility(rows.isEmpty() ? View.VISIBLE : View.GONE);
                        chatListView.setVisibility(rows.isEmpty() ? View.GONE : View.VISIBLE);
                    });
                });
            }

            fragmentView = contentView;
            return fragmentView;
        }
    }

    public static void showDeletedList() {
        ui(new Runnable() {
            @Override
            public final void run() {
                Main.lambda$showDeletedList$14();
            }
        });
    }

    static void lambda$showDeletedList$14() {
        try {
            BaseFragment lastFragment = LaunchActivity.getLastFragment();
            if (!(lastFragment instanceof ChatActivity) || db == null) {
                return;
            }
            openDeletedMessages((ChatActivity) lastFragment);
        } catch (Exception e3) {
            err("showDeleted", e3);
        }
    }

    

    public static String encodeData(String str, MessageObject messageObject) {

        int i;

        if (messageObject != null) {

            try {

                if (messageObject.messageOwner != null) {

                    int i2 = 1;

                    if (messageObject.isPhoto()) {

                        i = 1;

                    } else if (messageObject.isVideo()) {

                        i = 2;

                    } else if (messageObject.isVoice()) {

                        i = 3;

                    } else if (messageObject.isRoundVideo()) {

                        i = 4;

                    } else if (messageObject.isSticker() || messageObject.isAnimatedSticker()) {

                        i = 5;

                    } else if (messageObject.isGif()) {

                        i = 6;

                    } else if (messageObject.isMusic()) {

                        i = 7;

                    } else {

                        i = messageObject.getDocument() != null ? 8 : 0;

                    }

                    long j = 0;

                    try {

                        Object peer = gf(getMessageOwnerCompat(messageObject), "from_id");

                        if (peer != null) {

                            long pUid = gl(peer, "user_id", 0L);
                            long pCid = gl(peer, "chat_id", 0L);
                            long pChid = gl(peer, "channel_id", 0L);
                            if (pUid != 0) {

                                j = pUid;

                            } else if (pCid != 0) {

                                j = -pCid;

                            } else if (pChid != 0) {

                                j = -pChid;

                            }

                        }

                    } catch (Exception e) {

                    }

                    int i3 = messageObject.messageOwner.date;

                    if (!messageObject.isOutOwner()) {

                        i2 = 0;

                    }

                    return "#MAXMETA#o=" + i2 + "|d=" + i3 + "|s=" + j + "|m=" + i + "\n" + (str == null ? "" : str);

                }

            } catch (Exception e2) {

                return str == null ? "" : str;

            }

        }

        return str == null ? "" : str;

    }

    

    

    public static class Meta {

        int d;

        int m;

        int out;

        long s;

        String text;

        private Meta() {

            this.out = 0;

            this.d = 0;

            this.s = 0L;

            this.m = 0;

            this.text = "";

        }

    }

    

    public static Meta parseData(String str) {

        Meta meta = new Meta();

        if (str == null || !str.startsWith("#MAXMETA#")) {

            if (str == null) {

                str = "";

            }

            meta.text = str;

            return meta;

        }

        int indexOf = str.indexOf(10);

        if (indexOf < 0) {

            meta.text = str;

            return meta;

        }

        meta.text = str.substring(indexOf + 1);

        try {

            for (String str2 : str.substring(9, indexOf).split("\\|")) {

                String[] split = str2.split("=", 2);

                if (split.length == 2) {

                    if ("o".equals(split[0])) {

                        meta.out = Integer.parseInt(split[1]);

                    } else if ("d".equals(split[0])) {

                        meta.d = Integer.parseInt(split[1]);

                    } else if ("s".equals(split[0])) {

                        meta.s = Long.parseLong(split[1]);

                    } else if ("m".equals(split[0])) {

                        meta.m = Integer.parseInt(split[1]);

                    }

                }

            }

        } catch (Exception e) {

        }

        return meta;

    }

    

    public static String userNameOf(Object user) {

        if (user == null) {

            return null;

        }

        StringBuilder sb = new StringBuilder();

        String fn = gs(user, "first_name");
        if (fn != null) {

            sb.append(fn);

        }

        String ln = gs(user, "last_name");
        if (ln != null) {

            if (sb.length() > 0) {

                sb.append(' ');

            }

            sb.append(ln);

        }

        String trim = sb.toString().trim();

        if (trim.isEmpty()) {

            return null;

        }

        return trim;

    }

    private static MessageObject getMessage(int currentAccount, long did, int mid) {

        try {

            MessagesController mc = MessagesController.getInstance(currentAccount);

            // Bug fix: dialogMessagesByIds is keyed ONLY by message id, not by

            // (dialog_id, message_id). Message ids are scoped per-dialog in Telegram,

            // so two completely different chats can have a message with the same id.

            // Returning this without checking mo.getDialogId() == did could resolve to

            // a message from a totally different chat, which showed up as a phantom

            // "deleted message" entry that was never actually in this chat at all.

            Object fromById = mc.dialogMessagesByIds.get(mid);

            if (fromById instanceof MessageObject) {

                MessageObject moById = (MessageObject) fromById;

                if (moById.getDialogId() == did) return moById;

            }

            ArrayList<MessageObject> list = (ArrayList) mc.dialogMessage.get(did);

            if (list != null) {

                for (MessageObject mo : list) {

                    if (mo != null && mo.getId() == mid) return mo;

                }

            }

            if (SystemClock.elapsedRealtime() - loadElapsedMs > 10000L) {

                Object stored = MessagesStorage.getInstance(currentAccount).getMessage(did, mid);

                if (stored != null) return newMessageObjectCompat(currentAccount, stored, false, false);

            }

            org.telegram.ui.ActionBar.BaseFragment last = LaunchActivity.getLastFragment();

            if (last instanceof ChatActivity) {

                ChatActivity ca = (ChatActivity) last;

                if (ca.getCurrentAccount() == currentAccount && ca.getDialogId() == did) {

                    for (MessageObject mo : ca.messages) {

                        if (mo != null && mo.getId() == mid) return mo;

                    }

                }

            }

        } catch (Exception e) {}

        return null;

    }

    public static long getDialogIdFromMessage(Object msg) {
        if (msg == null) return 0L;
        long d = gl(msg, "dialog_id", 0L);
        if (d != 0) return d;
        return msgGetDialogIdCompat(msg);
    }

    public static int resolveAccount(Object source) {

        if (source instanceof BaseController) {

            try {

                AccountInstance ai = ((BaseController) source).getAccountInstance();

                if (ai != null) return ai.getCurrentAccount();

            } catch (Throwable ignore) {}

        }

        return UserConfig.selectedAccount;

    }

    public static void processEditsInUpdates(Object mcObj, Object updatesObj) {

        if (updatesObj == null) return;

        int currentAccount = resolveAccount(mcObj);

        try {

            if (isInst(updatesObj, CLS_UPDATES)) {

                ArrayList<Object> upds = gList(updatesObj, "updates");

                if (upds != null) {

                    int sz = upds.size();
                    int start = sz > 200 ? sz - 100 : 0;

                    for (int i = start; i < sz; i++) {

                        checkAndSaveEdit(upds.get(i), currentAccount);

                    }

                }

            } else if (isInst(updatesObj, CLS_UPDATE)) {

                checkAndSaveEdit(updatesObj, currentAccount);

            } else {

                Object singleUpd = gf(updatesObj, "update");

                if (isInst(singleUpd, CLS_UPDATE)) {

                    checkAndSaveEdit(singleUpd, currentAccount);

                }

                Object multUpds = gf(updatesObj, "updates");

                if (multUpds instanceof ArrayList) {

                    ArrayList list = (ArrayList) multUpds;
                    int sz = list.size();
                    int start = sz > 200 ? sz - 100 : 0;

                    for (int i = start; i < sz; i++) {

                        Object item = list.get(i);

                        if (isInst(item, CLS_UPDATE)) {

                            checkAndSaveEdit(item, currentAccount);

                        }

                    }

                }

            }

        } catch (Throwable t) {

        }

    }

    // ==================== Cross-version TL / Resource / ChatItemType compat ====================
    private static final Class<?> CLS_USER = resolveClass("org.telegram.tlgen.TLGen_User", "org.telegram.tgnet.TLRPC$User");
    private static final Class<?> CLS_CHAT = resolveClass("org.telegram.tlgen.TLGen_Chat", "org.telegram.tgnet.TLRPC$Chat");
    private static final Class<?> CLS_PEER = resolveClass("org.telegram.tlgen.TLGen_Peer", "org.telegram.tgnet.TLRPC$Peer");
    private static final Class<?> CLS_PEER_USER = resolveClass("org.telegram.tlgen.TLGen_Peer_peerUser", "org.telegram.tgnet.TLRPC$TL_peerUser");
    private static final Class<?> CLS_PEER_CHAT = resolveClass("org.telegram.tlgen.TLGen_Peer_peerChat", "org.telegram.tgnet.TLRPC$TL_peerChat");
    private static final Class<?> CLS_PEER_CHANNEL = resolveClass("org.telegram.tlgen.TLGen_Peer_peerChannel", "org.telegram.tgnet.TLRPC$TL_peerChannel");
    private static final Class<?> CLS_INPUT_PEER_USER = resolveClass("org.telegram.tlgen.TLGen_InputPeer_inputPeerUser", "org.telegram.tgnet.TLRPC$TL_inputPeerUser");
    private static final Class<?> CLS_INPUT_PEER_CHAT = resolveClass("org.telegram.tlgen.TLGen_InputPeer_inputPeerChat", "org.telegram.tgnet.TLRPC$TL_inputPeerChat");
    private static final Class<?> CLS_INPUT_PEER_CHANNEL = resolveClass("org.telegram.tlgen.TLGen_InputPeer_inputPeerChannel", "org.telegram.tgnet.TLRPC$TL_inputPeerChannel");
    private static final Class<?> CLS_INPUT_PEER_USER_FROM_MSG = resolveClass("org.telegram.tlgen.TLGen_InputPeer_inputPeerUserFromMessage", "org.telegram.tgnet.TLRPC$TL_inputPeerUserFromMessage");
    private static final Class<?> CLS_INPUT_PEER_CHANNEL_FROM_MSG = resolveClass("org.telegram.tlgen.TLGen_InputPeer_inputPeerChannelFromMessage", "org.telegram.tgnet.TLRPC$TL_inputPeerChannelFromMessage");
    private static final Class<?> CLS_DIALOG = resolveClass("org.telegram.tlgen.TLGen_Dialog", "org.telegram.tgnet.TLRPC$Dialog");
    private static final Class<?> CLS_MESSAGES_MESSAGES = resolveClass("org.telegram.tlgen.TLGen_messages_Messages", "org.telegram.tgnet.TLRPC$messages_Messages");
    private static final Class<?> CLS_UPDATES = resolveClass("org.telegram.tlgen.TLGen_Updates", "org.telegram.tgnet.TLRPC$Updates");
    private static final Class<?> CLS_UPDATE = resolveClass("org.telegram.tlgen.TLGen_Update", "org.telegram.tgnet.TLRPC$Update");
    private static final Class<?> CLS_USER_STATUS = resolveClass("org.telegram.tlgen.TLGen_UserStatus", "org.telegram.tgnet.TLRPC$UserStatus");
    private static final Class<?> CLS_STATUS_ONLINE = resolveClass("org.telegram.tlgen.TLGen_UserStatus_userStatusOnline", "org.telegram.tgnet.TLRPC$TL_userStatusOnline");
    private static final Class<?> CLS_STATUS_OFFLINE = resolveClass("org.telegram.tlgen.TLGen_UserStatus_userStatusOffline", "org.telegram.tgnet.TLRPC$TL_userStatusOffline");
    private static final Class<?> CLS_STATUS_RECENTLY = resolveClass("org.telegram.tlgen.TLGen_UserStatus_userStatusRecently", "org.telegram.tgnet.TLRPC$TL_userStatusRecently");
    private static final Class<?> CLS_STATUS_LAST_WEEK = resolveClass("org.telegram.tlgen.TLGen_UserStatus_userStatusLastWeek", "org.telegram.tgnet.TLRPC$TL_userStatusLastWeek");
    private static final Class<?> CLS_STATUS_LAST_MONTH = resolveClass("org.telegram.tlgen.TLGen_UserStatus_userStatusLastMonth", "org.telegram.tgnet.TLRPC$TL_userStatusLastMonth");
    private static final Class<?> CLS_STATUS_EMPTY = resolveClass("org.telegram.tlgen.TLGen_UserStatus_userStatusEmpty", "org.telegram.tgnet.TLRPC$TL_userStatusEmpty");
    private static final Class<?> CLS_OUTBOX_READ_DATE = resolveClass("org.telegram.tlgen.TLGen_OutboxReadDate", "org.telegram.tgnet.TLRPC$TL_outboxReadDate");
    private static final Class<?> CLS_MESSAGE = resolveClass("org.telegram.tgnet.TLRPC$Message", "org.telegram.tlgen.TLGen_Message");
    private static final Class<?> CLS_TL_MESSAGE = resolveClass("org.telegram.tgnet.TLRPC$TL_message", "org.telegram.tlgen.TLGen_Message_message");
    private static final Class<?> CLS_MESSAGE_EMPTY = resolveClass("org.telegram.tgnet.TLRPC$TL_messageEmpty", "org.telegram.tlgen.TLGen_Message_messageEmpty");
    private static final Class<?> CLS_MESSAGE_MEDIA_EMPTY = resolveClass("org.telegram.tgnet.TLRPC$TL_messageMediaEmpty", "org.telegram.tlgen.TLGen_MessageMedia_messageMediaEmpty");
    private static final Class<?> CLS_MESSAGE_REPLY_HEADER = resolveClass("org.telegram.tgnet.TLRPC$TL_messageReplyHeader", "org.telegram.tlgen.TLGen_MessageReplyHeader_messageReplyHeader");
    private static final Class<?> CLS_ACTION_HISTORY_CLEAR = resolveClass("org.telegram.tlgen.TLGen_MessageAction_messageActionHistoryClear", "org.telegram.tgnet.TLRPC$TL_messageActionHistoryClear");
    private static final Class<?> CLS_ACTION_CHAT_EDIT_TITLE = resolveClass("org.telegram.tlgen.TLGen_MessageAction_messageActionChatEditTitle", "org.telegram.tgnet.TLRPC$TL_messageActionChatEditTitle");
    private static final Class<?> CLS_MESSAGE_ENTITY = resolveClass("org.telegram.tgnet.TLRPC$MessageEntity");
    private static final Class<?> CLS_ENTITY_CUSTOM_EMOJI = resolveClass("org.telegram.tgnet.TLRPC$TL_messageEntityCustomEmoji");
    private static final Class<?> CLS_ENTITY_TEXT_URL = resolveClass("org.telegram.tgnet.TLRPC$TL_messageEntityTextUrl");
    private static final Class<?> CLS_DOCUMENT = resolveClass("org.telegram.tgnet.TLRPC$Document");
    private static final Class<?> CLS_TL_DOCUMENT = resolveClass("org.telegram.tgnet.TLRPC$TL_document");
    private static final Class<?> CLS_DOC_ENCRYPTED = resolveClass("org.telegram.tgnet.TLRPC$TL_documentEncrypted");
    private static final Class<?> CLS_DOC_ATTR_VIDEO = resolveClass("org.telegram.tgnet.TLRPC$TL_documentAttributeVideo");
    private static final Class<?> CLS_DOC_ATTR_ANIMATED = resolveClass("org.telegram.tgnet.TLRPC$TL_documentAttributeAnimated");
    private static final Class<?> CLS_REQ_CH_READ_CONTENTS = resolveClass("org.telegram.tlgen.TLMethod_channels_readMessageContents", "org.telegram.tgnet.TLRPC$TL_channels_readMessageContents");
    private static final Class<?> CLS_REQ_MSG_READ_CONTENTS = resolveClass("org.telegram.tlgen.TLMethod_messages_readMessageContents", "org.telegram.tgnet.TLRPC$TL_messages_readMessageContents");
    private static final Class<?> CLS_REQ_MSG_GET_HISTORY = resolveClass("org.telegram.tlgen.TLMethod_messages_getHistory", "org.telegram.tgnet.TLRPC$TL_messages_getHistory");
    private static final Class<?> CLS_REQ_CH_READ_HISTORY = resolveClass("org.telegram.tlgen.TLMethod_channels_readHistory", "org.telegram.tgnet.TLRPC$TL_channels_readHistory");
    private static final Class<?> CLS_REQ_MSG_READ_HISTORY = resolveClass("org.telegram.tlgen.TLMethod_messages_readHistory", "org.telegram.tgnet.TLRPC$TL_messages_readHistory", "org.telegram.tgnet.tl.TL_messages$TL_messages_readHistory");
    private static final Class<?> CLS_REQ_GET_OUTBOX_READ_DATE = resolveClass("org.telegram.tlgen.TLMethod_messages_getOutboxReadDate", "org.telegram.tgnet.TLRPC$TL_messages_getOutboxReadDate");
    private static final Class<?> CLS_REQ_CH_GET_MESSAGES = resolveClass("org.telegram.tlgen.TLMethod_channels_getMessages", "org.telegram.tgnet.TLRPC$TL_channels_getMessages");
    private static final Class<?> CLS_REQ_MSG_GET_MESSAGES = resolveClass("org.telegram.tlgen.TLMethod_messages_getMessages", "org.telegram.tgnet.TLRPC$TL_messages_getMessages");
    private static final Class<?> CLS_REQ_USERS_GET_USERS = resolveClass("org.telegram.tlgen.TLMethod_users_getUsers", "org.telegram.tgnet.TLRPC$TL_users_getUsers");
    private static final Class<?> CLS_REQ_ACC_UPDATE_STATUS = resolveClass("org.telegram.tlgen.TLMethod_account_updateStatus", "org.telegram.tgnet.tl.TL_account$updateStatus");
    private static final Class<?> CLS_INPUT_MSG_ID = resolveClass("org.telegram.tlgen.TLGen_InputMessage_inputMessageID", "org.telegram.tgnet.TLRPC$TL_inputMessageID");
    private static final Class<?> CLS_REQ_DELEGATE = resolveClass("org.telegram.tgnet.RequestDelegate");
    private static final Class<?> CLS_SEND_MSG_PARAMS = resolveClass("org.telegram.messenger.SendMessagesHelper$SendMessageParams");
    private static final Class<?> CLS_R_DRAWABLE = resolveClass("org.telegram.messenger.R$drawable");
    private static final Class<?> CLS_R_STRING = resolveClass("org.telegram.messenger.R$string");
    private static final ConcurrentHashMap<String, Integer> sResCache = new ConcurrentHashMap<>();
    private static volatile Method sSendReq2 = null;
    private static volatile boolean sSendReq2Checked = false;
    private static volatile Method sPutMessages8 = null;
    private static volatile boolean sPutMessages8Checked = false;
    private static volatile Method sMsgGetDialogId = null;
    private static volatile boolean sMsgGetDialogIdChecked = false;
    private static volatile Method sMsgDeser = null;
    private static volatile Method sEntDeser = null;
    private static volatile Method sChatIsChannel = null;
    private static volatile Method sMcGetInputChannelChat = null;
    private static volatile Method sMcGetInputChannelLong = null;
    private static volatile Method sMcGetInputUser = null;
    private static volatile Method sMcGetInputPeerLong = null;
    private static volatile Method sMsgCtor4 = null;
    private static volatile Method sGetPathAttach2 = null;
    private static volatile Method sGetPathAttach1 = null;
    private static volatile Method sLoadFile4 = null;
    private static volatile Method sLoadFileLoc5 = null;
    private static volatile Method sClosestPhotoSize = null;
    private static volatile Method sImgLocForPhoto = null;
    private static volatile Method sAddRecentGif = null;
    private static volatile Method sGetGroupStickerSet = null;
    private static volatile Method sFormatUserStatus = null;
    private static volatile Method sSendMessageParams = null;
    private static volatile Object sChatItemTypeAction = null;
    private static volatile boolean sChatItemTypeChecked = false;
    private static volatile Field sContentTypeField = null;

    interface RespCb {
        void run(Object response, Object error);
    }

    static boolean isInst(Object o, Class<?> cls) {
        return o != null && cls != null && cls.isInstance(o);
    }

    static Object newInst(Class<?> cls) {
        if (cls == null) return null;
        try {
            return cls.getDeclaredConstructor().newInstance();
        } catch (Throwable t) {
            try {
                return cls.newInstance();
            } catch (Throwable ignored) {
                return null;
            }
        }
    }

    static int gi(Object o, String f, int def) {
        Object v = gf(o, f);
        return v instanceof Number ? ((Number) v).intValue() : def;
    }

    static long gl(Object o, String f, long def) {
        Object v = gf(o, f);
        return v instanceof Number ? ((Number) v).longValue() : def;
    }

    static boolean gb(Object o, String f, boolean def) {
        Object v = gf(o, f);
        return v instanceof Boolean ? ((Boolean) v).booleanValue() : def;
    }

    static String gs(Object o, String f) {
        Object v = gf(o, f);
        return v instanceof String ? (String) v : (v != null ? String.valueOf(v) : null);
    }

    @SuppressWarnings("unchecked")
    static ArrayList<Object> gList(Object o, String f) {
        Object v = gf(o, f);
        return v instanceof ArrayList ? (ArrayList<Object>) v : null;
    }

    static Object makeReqDelegate(final RespCb cb) {
        if (cb == null || CLS_REQ_DELEGATE == null) return null;
        try {
            return Proxy.newProxyInstance(CLS_REQ_DELEGATE.getClassLoader(), new Class<?>[]{CLS_REQ_DELEGATE}, new InvocationHandler() {
                @Override
                public Object invoke(Object proxy, Method method, Object[] args) {
                    String mn = method.getName();
                    if ("toString".equals(mn)) return "ExteraMaxReqDelegate";
                    if ("hashCode".equals(mn)) return System.identityHashCode(proxy);
                    if ("equals".equals(mn)) return proxy == (args != null && args.length > 0 ? args[0] : null);
                    if (args != null && args.length >= 2) {
                        cb.run(args[0], args[1]);
                    } else if (args != null && args.length == 1) {
                        cb.run(args[0], null);
                    } else {
                        cb.run(null, null);
                    }
                    return null;
                }
            });
        } catch (Throwable t) {
            return null;
        }
    }

    static void sendReqCompat(ConnectionsManager cm, Object req, RespCb cb) {
        if (cm == null || req == null) return;
        try {
            if (!sSendReq2Checked) {
                sSendReq2Checked = true;
                for (Method m : ConnectionsManager.class.getMethods()) {
                    if ("sendRequest".equals(m.getName()) && m.getParameterTypes().length == 2) {
                        sSendReq2 = m;
                        break;
                    }
                }
            }
            if (sSendReq2 != null) {
                sSendReq2.invoke(cm, req, makeReqDelegate(cb));
            }
        } catch (Throwable t) {
            err("sendReqCompat", new Exception(t));
        }
    }

    static void addGetMsgId(Object req, int mid) {
        if (req == null) return;
        try {
            ArrayList<Object> ids = gList(req, "id");
            if (ids == null) {
                ids = new ArrayList<>();
                sf(req, "id", ids);
            }
            boolean useInputMsg = req.getClass().getName().startsWith("org.telegram.tlgen.");
            if (useInputMsg && CLS_INPUT_MSG_ID != null) {
                Object im = newInst(CLS_INPUT_MSG_ID);
                if (im != null) {
                    sf(im, "id", Integer.valueOf(mid));
                    ids.add(im);
                    return;
                }
            }
            ids.add(Integer.valueOf(mid));
        } catch (Throwable t) {
            err("addGetMsgId", new Exception(t));
        }
    }

    static void setDateContentType(MessageObject mo) {
        if (mo == null) return;
        try {
            if (sContentTypeField == null) {
                sContentTypeField = findField(MessageObject.class, "contentType");
            }
            if (sContentTypeField == null) return;
            Class<?> ft = sContentTypeField.getType();
            if (ft == Integer.TYPE || ft == Integer.class) {
                sContentTypeField.set(mo, Integer.valueOf(1));
            } else {
                if (!sChatItemTypeChecked) {
                    sChatItemTypeChecked = true;
                    try {
                        Method mOf = ft.getMethod("of", Integer.TYPE);
                        sChatItemTypeAction = mOf.invoke(null, Integer.valueOf(1));
                    } catch (Throwable t1) {
                        try {
                            Field fAct = ft.getField("ACTION");
                            sChatItemTypeAction = fAct.get(null);
                        } catch (Throwable ignored) {}
                    }
                }
                if (sChatItemTypeAction != null) {
                    sContentTypeField.set(mo, sChatItemTypeAction);
                }
            }
        } catch (Throwable ignored) {}
    }

    static int resId(String type, String name) {
        String key = type + ":" + name;
        Integer cached = sResCache.get(key);
        if (cached != null) return cached.intValue();
        int id = 0;
        try {
            Context ctx = ApplicationLoader.applicationContext;
            if (ctx != null) {
                id = ctx.getResources().getIdentifier(name, type, ctx.getPackageName());
            }
        } catch (Throwable ignored) {}
        if (id == 0) {
            try {
                Class<?> rc = "drawable".equals(type) ? CLS_R_DRAWABLE : ("string".equals(type) ? CLS_R_STRING : null);
                if (rc != null) {
                    id = rc.getField(name).getInt(null);
                }
            } catch (Throwable ignored) {}
        }
        sResCache.put(key, Integer.valueOf(id));
        return id;
    }

    static int resDrawable(String name) { return resId("drawable", name); }
    static int resString(String name) { return resId("string", name); }

    static String getStrCompat(String key, String fallback) {
        int id = resString(key);
        if (id != 0) {
            try {
                String s = LocaleController.getString(key, id);
                if (s != null) return s;
            } catch (Throwable ignored) {}
            try {
                String s = LocaleController.getString(id);
                if (s != null) return s;
            } catch (Throwable ignored) {}
        }
        return fallback;
    }

    static boolean chatIsChannel(Object chat) {
        if (chat == null) return false;
        try {
            if (sChatIsChannel == null) {
                for (Method m : ChatObject.class.getMethods()) {
                    if ("isChannel".equals(m.getName()) && m.getParameterTypes().length == 1) {
                        sChatIsChannel = m;
                        break;
                    }
                }
            }
            if (sChatIsChannel != null) {
                Object r = sChatIsChannel.invoke(null, chat);
                return r instanceof Boolean && ((Boolean) r).booleanValue();
            }
        } catch (Throwable ignored) {}
        return false;
    }

    static Object getInputChannelCompat(Object chat) {
        if (chat == null) return null;
        try {
            if (sMcGetInputChannelChat == null) {
                for (Method m : MessagesController.class.getMethods()) {
                    if ("getInputChannel".equals(m.getName()) && java.lang.reflect.Modifier.isStatic(m.getModifiers()) && m.getParameterTypes().length == 1 && m.getParameterTypes()[0].isInstance(chat)) {
                        sMcGetInputChannelChat = m;
                        break;
                    }
                }
            }
            if (sMcGetInputChannelChat != null) return sMcGetInputChannelChat.invoke(null, chat);
        } catch (Throwable ignored) {}
        return null;
    }

    static Object getInputChannelByIdCompat(MessagesController mc, long chId) {
        if (mc == null) return null;
        try {
            if (sMcGetInputChannelLong == null) {
                sMcGetInputChannelLong = MessagesController.class.getMethod("getInputChannel", Long.TYPE);
            }
            return sMcGetInputChannelLong.invoke(mc, Long.valueOf(chId));
        } catch (Throwable ignored) {}
        return null;
    }

    static Object getInputPeerCompat(MessagesController mc, long did) {
        if (mc == null) return null;
        try {
            if (sMcGetInputPeerLong == null) {
                sMcGetInputPeerLong = MessagesController.class.getMethod("getInputPeer", Long.TYPE);
            }
            return sMcGetInputPeerLong.invoke(mc, Long.valueOf(did));
        } catch (Throwable ignored) {}
        return null;
    }

    static Object getInputUserCompat(MessagesController mc, Object user) {
        if (mc == null || user == null) return null;
        try {
            if (sMcGetInputUser == null) {
                for (Method m : MessagesController.class.getMethods()) {
                    if ("getInputUser".equals(m.getName()) && !java.lang.reflect.Modifier.isStatic(m.getModifiers()) && m.getParameterTypes().length == 1 && m.getParameterTypes()[0].isInstance(user)) {
                        sMcGetInputUser = m;
                        break;
                    }
                }
            }
            if (sMcGetInputUser != null) return sMcGetInputUser.invoke(mc, user);
        } catch (Throwable ignored) {}
        return null;
    }

    static void putMessagesCompat(int account, ArrayList<?> msgs, boolean withTransaction, boolean useQueue, boolean doNotUpdateDialogs, int downloadMask, boolean isThread, int mode, long topicId) {
        try {
            MessagesStorage ms = MessagesStorage.getInstance(account);
            if (ms == null || msgs == null || msgs.isEmpty()) return;
            if (!sPutMessages8Checked) {
                sPutMessages8Checked = true;
                for (Method m : MessagesStorage.class.getMethods()) {
                    if ("putMessages".equals(m.getName()) && m.getParameterTypes().length == 8 && m.getParameterTypes()[0] == ArrayList.class) {
                        sPutMessages8 = m;
                        break;
                    }
                }
            }
            if (sPutMessages8 != null) {
                Class<?> p7 = sPutMessages8.getParameterTypes()[7];
                Object lastArg = (p7 == Long.TYPE || p7 == Long.class) ? (Object) Long.valueOf(topicId) : (Object) Integer.valueOf((int) topicId);
                sPutMessages8.invoke(ms, msgs, Boolean.valueOf(withTransaction), Boolean.valueOf(useQueue), Boolean.valueOf(doNotUpdateDialogs), Integer.valueOf(downloadMask), Boolean.valueOf(isThread), Integer.valueOf(mode), lastArg);
            }
        } catch (Throwable t) {
            err("putMessagesCompat", new Exception(t));
        }
    }

    static long msgGetDialogIdCompat(Object msg) {
        if (msg == null) return 0L;
        try {
            if (!sMsgGetDialogIdChecked) {
                sMsgGetDialogIdChecked = true;
                for (Method m : MessageObject.class.getMethods()) {
                    if ("getDialogId".equals(m.getName()) && java.lang.reflect.Modifier.isStatic(m.getModifiers()) && m.getParameterTypes().length == 1 && !m.getParameterTypes()[0].isPrimitive()) {
                        sMsgGetDialogId = m;
                        break;
                    }
                }
            }
            if (sMsgGetDialogId != null) {
                Object r = sMsgGetDialogId.invoke(null, msg);
                if (r instanceof Number) return ((Number) r).longValue();
            }
        } catch (Throwable ignored) {}
        Object peer = gf(msg, "peer_id");
        return peer2did(peer);
    }

    static MessageObject newMessageObjectCompat(int account, Object msg, boolean generateLayout, boolean checkMediaExists) {
        if (msg == null) return null;
        try {
            for (java.lang.reflect.Constructor<?> c : MessageObject.class.getConstructors()) {
                Class<?>[] p = c.getParameterTypes();
                if (p.length == 4 && p[0] == Integer.TYPE && p[2] == Boolean.TYPE && p[3] == Boolean.TYPE && p[1].isInstance(msg)) {
                    return (MessageObject) c.newInstance(Integer.valueOf(account), msg, Boolean.valueOf(generateLayout), Boolean.valueOf(checkMediaExists));
                }
            }
        } catch (Throwable t) {
            err("newMessageObjectCompat", new Exception(t));
        }
        return null;
    }

    static void setMessageOwnerCompat(MessageObject mo, Object msg) {
        if (mo == null) return;
        sf(mo, "messageOwner", msg);
    }

    static Object getMessageOwnerCompat(MessageObject mo) {
        return mo == null ? null : gf(mo, "messageOwner");
    }

    static Object deserializeMsgCompat(SerializedData sd, int constructor) {
        if (sd == null || CLS_MESSAGE == null) return null;
        try {
            if (sMsgDeser == null) {
                for (Method m : CLS_MESSAGE.getMethods()) {
                    if ("TLdeserialize".equals(m.getName()) && m.getParameterTypes().length == 3) {
                        sMsgDeser = m;
                        break;
                    }
                }
            }
            if (sMsgDeser != null) {
                return sMsgDeser.invoke(null, sd, Integer.valueOf(constructor), Boolean.FALSE);
            }
        } catch (Throwable ignored) {}
        return null;
    }

    static Object deserializeEntCompat(SerializedData sd, int constructor) {
        if (sd == null || CLS_MESSAGE_ENTITY == null) return null;
        try {
            if (sEntDeser == null) {
                for (Method m : CLS_MESSAGE_ENTITY.getMethods()) {
                    if ("TLdeserialize".equals(m.getName()) && m.getParameterTypes().length == 3) {
                        sEntDeser = m;
                        break;
                    }
                }
            }
            if (sEntDeser != null) {
                return sEntDeser.invoke(null, sd, Integer.valueOf(constructor), Boolean.FALSE);
            }
        } catch (Throwable ignored) {}
        return null;
    }

    static File getPathToAttachCompat(FileLoader fl, Object attach, boolean forceCache) {
        if (fl == null || attach == null) return null;
        try {
            for (Method m : FileLoader.class.getMethods()) {
                if ("getPathToAttach".equals(m.getName()) && m.getParameterTypes().length == 2 && m.getParameterTypes()[1] == Boolean.TYPE && m.getParameterTypes()[0].isInstance(attach)) {
                    return (File) m.invoke(fl, attach, Boolean.valueOf(forceCache));
                }
            }
        } catch (Throwable ignored) {}
        return null;
    }

    static File getPathToAttachCompat(FileLoader fl, Object attach) {
        if (fl == null || attach == null) return null;
        try {
            for (Method m : FileLoader.class.getMethods()) {
                if ("getPathToAttach".equals(m.getName()) && m.getParameterTypes().length == 1 && m.getParameterTypes()[0].isInstance(attach)) {
                    return (File) m.invoke(fl, attach);
                }
            }
        } catch (Throwable ignored) {}
        return null;
    }

    static void loadFileDocCompat(FileLoader fl, Object doc, Object parent, int priority, int cacheType) {
        if (fl == null || doc == null) return;
        try {
            for (Method m : FileLoader.class.getMethods()) {
                if ("loadFile".equals(m.getName()) && m.getParameterTypes().length == 4 && m.getParameterTypes()[0].isInstance(doc)) {
                    m.invoke(fl, doc, parent, Integer.valueOf(priority), Integer.valueOf(cacheType));
                    return;
                }
            }
        } catch (Throwable ignored) {}
    }

    static void loadFileLocCompat(FileLoader fl, ImageLocation loc, Object parent, String ext, int priority, int cacheType) {
        if (fl == null || loc == null) return;
        try {
            for (Method m : FileLoader.class.getMethods()) {
                if ("loadFile".equals(m.getName()) && m.getParameterTypes().length == 5 && m.getParameterTypes()[0] == ImageLocation.class) {
                    m.invoke(fl, loc, parent, ext, Integer.valueOf(priority), Integer.valueOf(cacheType));
                    return;
                }
            }
        } catch (Throwable ignored) {}
    }

    static Object getClosestPhotoSizeCompat(Object sizes, int side) {
        if (!(sizes instanceof ArrayList)) return null;
        try {
            for (Method m : FileLoader.class.getMethods()) {
                if ("getClosestPhotoSizeWithSize".equals(m.getName()) && m.getParameterTypes().length == 2) {
                    return m.invoke(null, sizes, Integer.valueOf(side));
                }
            }
        } catch (Throwable ignored) {}
        return null;
    }

    static ImageLocation imgLocForPhotoCompat(Object photoSize, Object photo) {
        if (photoSize == null || photo == null) return null;
        try {
            for (Method m : ImageLocation.class.getMethods()) {
                if ("getForPhoto".equals(m.getName()) && m.getParameterTypes().length == 2 && m.getParameterTypes()[0].isInstance(photoSize) && m.getParameterTypes()[1].isInstance(photo)) {
                    return (ImageLocation) m.invoke(null, photoSize, photo);
                }
            }
        } catch (Throwable ignored) {}
        return null;
    }

    static void addRecentGifCompat(int account, Object doc, int date, boolean fromUser) {
        if (doc == null) return;
        try {
            org.telegram.messenger.MediaDataController mdc = org.telegram.messenger.MediaDataController.getInstance(account);
            for (Method m : org.telegram.messenger.MediaDataController.class.getMethods()) {
                if ("addRecentGif".equals(m.getName()) && m.getParameterTypes().length == 3 && m.getParameterTypes()[0].isInstance(doc)) {
                    m.invoke(mdc, doc, Integer.valueOf(date), Boolean.valueOf(fromUser));
                    return;
                }
            }
        } catch (Throwable ignored) {}
    }

    static Object getGroupStickerSetCompat(int account, Object emojiSet) {
        if (emojiSet == null) return null;
        try {
            org.telegram.messenger.MediaDataController mdc = org.telegram.messenger.MediaDataController.getInstance(account);
            for (Method m : org.telegram.messenger.MediaDataController.class.getMethods()) {
                if ("getGroupStickerSetById".equals(m.getName()) && m.getParameterTypes().length == 1 && m.getParameterTypes()[0].isInstance(emojiSet)) {
                    return m.invoke(mdc, emojiSet);
                }
            }
        } catch (Throwable ignored) {}
        return null;
    }

    static String formatUserStatusCompat(int account, Object user) {
        if (user == null) return null;
        try {
            for (Method m : LocaleController.class.getMethods()) {
                if ("formatUserStatus".equals(m.getName()) && m.getParameterTypes().length == 2 && m.getParameterTypes()[0] == Integer.TYPE && m.getParameterTypes()[1].isInstance(user)) {
                    Object r = m.invoke(null, Integer.valueOf(account), user);
                    return r instanceof String ? (String) r : null;
                }
            }
        } catch (Throwable ignored) {}
        return null;
    }

    static void sendMessageParamsCompat(int account, Object params) {
        if (params == null) return;
        try {
            SendMessagesHelper smh = SendMessagesHelper.getInstance(account);
            for (Method m : SendMessagesHelper.class.getMethods()) {
                if ("sendMessage".equals(m.getName()) && m.getParameterTypes().length == 1 && m.getParameterTypes()[0].isInstance(params)) {
                    m.invoke(smh, params);
                    return;
                }
            }
        } catch (Throwable t) {
            err("sendMessageParamsCompat", new Exception(t));
        }
    }

    static void setAvatarInfoCompat(Object ad, Object obj) {
        if (ad == null || obj == null) return;
        try {
            for (Method m : ad.getClass().getMethods()) {
                if ("setInfo".equals(m.getName()) && m.getParameterTypes().length == 1 && m.getParameterTypes()[0].isInstance(obj) && m.getParameterTypes()[0] != TLObject.class) {
                    m.invoke(ad, obj);
                    return;
                }
            }
            if (obj instanceof TLObject) {
                Method m = ad.getClass().getMethod("setInfo", TLObject.class);
                m.invoke(ad, obj);
            }
        } catch (Throwable ignored) {}
    }

    static void setChatAvatarCompat(Object container, Object chat) {
        if (container == null || chat == null) return;
        try {
            for (Method m : container.getClass().getMethods()) {
                if ("setChatAvatar".equals(m.getName()) && m.getParameterTypes().length == 1 && m.getParameterTypes()[0].isInstance(chat)) {
                    m.invoke(container, chat);
                    return;
                }
            }
        } catch (Throwable ignored) {}
    }

    static void setUserAvatarCompat(Object container, Object user) {
        if (container == null || user == null) return;
        try {
            for (Method m : container.getClass().getMethods()) {
                if ("setUserAvatar".equals(m.getName()) && m.getParameterTypes().length == 1 && m.getParameterTypes()[0].isInstance(user)) {
                    m.invoke(container, user);
                    return;
                }
            }
        } catch (Throwable ignored) {}
    }

    private static volatile Method sMcGetChat = null;
    private static volatile Method sMcGetUser = null;
    private static volatile Method sMcGetChatFull = null;
    private static volatile Method sUcGetCurrentUser = null;
    private static volatile Method sCaGetCurrentChat = null;
    private static volatile Method sMoGenerateLayout = null;

    static Object getChatCompat(MessagesController mc, long id) {
        if (mc == null) return null;
        try {
            if (sMcGetChat == null) sMcGetChat = MessagesController.class.getMethod("getChat", Long.class);
            return sMcGetChat.invoke(mc, Long.valueOf(id));
        } catch (Throwable ignored) {}
        return null;
    }

    static Object getUserCompat(MessagesController mc, long id) {
        if (mc == null) return null;
        try {
            if (sMcGetUser == null) sMcGetUser = MessagesController.class.getMethod("getUser", Long.class);
            return sMcGetUser.invoke(mc, Long.valueOf(id));
        } catch (Throwable ignored) {}
        return null;
    }

    static Object getChatFullCompat(MessagesController mc, long id) {
        if (mc == null) return null;
        try {
            if (sMcGetChatFull == null) sMcGetChatFull = MessagesController.class.getMethod("getChatFull", Long.TYPE);
            return sMcGetChatFull.invoke(mc, Long.valueOf(id));
        } catch (Throwable ignored) {}
        return null;
    }

    static Object getCurrentUserCompat(UserConfig uc) {
        if (uc == null) return null;
        try {
            if (sUcGetCurrentUser == null) sUcGetCurrentUser = UserConfig.class.getMethod("getCurrentUser");
            return sUcGetCurrentUser.invoke(uc);
        } catch (Throwable ignored) {}
        return null;
    }

    static Object getCurrentChatCompat(ChatActivity ca) {
        if (ca == null) return null;
        try {
            if (sCaGetCurrentChat == null) sCaGetCurrentChat = ChatActivity.class.getMethod("getCurrentChat");
            return sCaGetCurrentChat.invoke(ca);
        } catch (Throwable ignored) {}
        return null;
    }

    static void generateLayoutCompat(MessageObject mo) {
        if (mo == null) return;
        try {
            if (sMoGenerateLayout == null) {
                for (Method m : MessageObject.class.getMethods()) {
                    if ("generateLayout".equals(m.getName()) && m.getParameterTypes().length == 1) {
                        sMoGenerateLayout = m;
                        break;
                    }
                }
            }
            if (sMoGenerateLayout != null) sMoGenerateLayout.invoke(mo, new Object[]{null});
        } catch (Throwable ignored) {}
    }

    static boolean canDeleteMessageCompat(MessageObject mo, boolean isScheduled, Object chat) {
        if (mo == null) return false;
        try {
            for (Method m : MessageObject.class.getMethods()) {
                if ("canDeleteMessage".equals(m.getName()) && m.getParameterTypes().length == 2 && m.getParameterTypes()[0] == Boolean.TYPE) {
                    if (chat == null || m.getParameterTypes()[1].isInstance(chat)) {
                        Object r = m.invoke(mo, Boolean.valueOf(isScheduled), chat);
                        return r instanceof Boolean && ((Boolean) r).booleanValue();
                    }
                }
            }
        } catch (Throwable ignored) {}
        return false;
    }

    private static Class<?> resolveClass(String... names) {

        for (String name : names) {

            try {

                return Class.forName(name);

            } catch (Throwable ignored) {}

        }

        return null;

    }

    private static final Class<?> CLS_EDIT_MSG = resolveClass("org.telegram.tlgen.TLGen_Update_updateEditMessage", "org.telegram.tgnet.tl.TL_update$TL_updateEditMessage", "org.telegram.tgnet.TLRPC$TL_updateEditMessage");

    private static final Class<?> CLS_EDIT_CHAN_MSG = resolveClass("org.telegram.tlgen.TLGen_Update_updateEditChannelMessage", "org.telegram.tgnet.tl.TL_update$TL_updateEditChannelMessage", "org.telegram.tgnet.TLRPC$TL_updateEditChannelMessage");

    private static final Class<?> CLS_EDIT_EPH_MSG = resolveClass("org.telegram.tlgen.TLGen_Update_updateEditEphemeralMessage", "org.telegram.tgnet.tl.TL_update$TL_updateEditEphemeralMessage", "org.telegram.tgnet.TLRPC$TL_updateEditEphemeralMessage");

    private static void checkAndSaveEdit(Object upd, int currentAccount) {

        if (upd == null) return;

        Class<?> c = upd.getClass();

        if (c == CLS_EDIT_MSG || c == CLS_EDIT_CHAN_MSG || c == CLS_EDIT_EPH_MSG) {

            Object msgObj = gf(upd, "message");

            if (isInst(msgObj, CLS_MESSAGE)) {

                Object msg = msgObj;

                if (!gb(msg, "out", false)) {

                    processEditedMessage(msg, currentAccount);

                }

            }

        }

    }

    private static void processEditedMessage(final Object message, final int currentAccount) {

        if (message == null || gb(message, "out", false)) return;

        final long did = getDialogIdFromMessage(message);

        if (did == 0) return;

        if (!Main.cfg.b("save_bot_chats", false)) {

            try {

                Object user = getUserCompat(MessagesController.getInstance(currentAccount), did);

                if (user != null && gb(user, "bot", false)) return;

            } catch (Exception ignore) {}

        }

        final int mid = gi(message, "id", 0);

        Main.db.postToDbThread(() -> {

            try {

                MessageObject oldObj = getMessage(currentAccount, did, mid);

                Object oldMsg = getMessageOwnerCompat(oldObj);
                if (oldObj != null && !oldObj.isOut() && oldMsg != null) {

                    String oldText = gs(oldMsg, "message");
                    if (oldText == null) oldText = "";

                    String newText = gs(message, "message");
                    if (newText == null) newText = "";

                    boolean textChanged = !oldText.equals(newText);

                    int newEd = gi(message, "edit_date", 0);
                    int oldEd = gi(oldMsg, "edit_date", 0);
                    boolean editDateChanged = newEd != 0 && newEd != oldEd;

                    Object oldMedia = gf(oldMsg, "media");
                    Object newMedia = gf(message, "media");
                    boolean mediaChanged = (oldMedia == null && newMedia != null) || (oldMedia != null && newMedia == null);

                    if (textChanged || editDateChanged || mediaChanged) {

                        if (!Main.db.hasEdits(did, mid)) {

                            Main.db.saveOrig(did, mid, oldMsg);

                        }

                        Main.db.saveVer(did, mid, message);

                    }

                }

            } catch (Throwable t) {

            }

        });

    }

    

    public static class DeletedMessagesFragment extends BaseFragment {

        private long did;
        private Object currentUser;
        private Object currentChat;
        private RecyclerListView chatListView;
        private DeletedAdapter adapter;
        private TextView emptyView;
        private SizeNotifierFrameLayout contentView;
        private Theme.ResourcesProvider resourcesProvider;
        private boolean loadingMessages;
        private int reloadGeneration;

        public DeletedMessagesFragment() {
            super();
        }

        public DeletedMessagesFragment(Bundle args) {
            super(args);
        }

        public static DeletedMessagesFragment newInstance(long did) {
            Bundle b = new Bundle();
            b.putLong("did", did);
            b.putLong("dialog_id", did);
            DeletedMessagesFragment f = new DeletedMessagesFragment(b);
            f.did = did;
            return f;
        }

        void setDialogId(long d) {
            did = d;
            if (arguments == null) {
                arguments = new Bundle();
            }
            arguments.putLong("did", d);
            arguments.putLong("dialog_id", d);
        }

        @Override public boolean onFragmentCreate() {
            try {
                Bundle args = getArguments();
                if (args != null) {
                    if (args.containsKey("did")) did = args.getLong("did");
                    else if (args.containsKey("dialog_id")) did = args.getLong("dialog_id");
                }
                MessagesController mc = MessagesController.getInstance(getCurrentAccount());
                if (did > 0) {
                    currentUser = getUserCompat(mc, did);
                } else if (did < 0) {
                    long chatId = -did;
                    if (chatId > 1000000000000L) chatId -= 1000000000000L;
                    currentChat = getChatCompat(mc, chatId);
                }
            } catch (Throwable e) {}
            return super.onFragmentCreate();
        }

        @Override public View createView(Context context) {
            try {
                hasOwnBackground = true;
                Theme.createChatResources(context, false);
                resourcesProvider = getResourceProvider();
                final M3Palette pal = M3Palette.resolve(context);

                if (actionBar == null) {
                    actionBar = createActionBar(context);
                }
                if (actionBar != null) {
                    actionBar.setAddToContainer(false);
                    actionBar.setOccupyStatusBar(!AndroidUtilities.isTablet());
                    actionBar.setBackButtonDrawable(new BackDrawable(false));
                    actionBar.setAllowOverlayTitle(false);
                    styleActionBarM3(actionBar, pal);

                    actionBar.setActionBarMenuOnItemClick(new ActionBar.ActionBarMenuOnItemClick() {
                        @Override public void onItemClick(int id) {
                            if (id == -1) {
                                finishFragment();
                            } else if (id == 11) {
                                try {
                                    if (getParentActivity() == null) return;
                                    M3Palette dlgPal = M3Palette.resolve(getParentActivity());
                                    org.telegram.ui.ActionBar.AlertDialog.Builder builder = new org.telegram.ui.ActionBar.AlertDialog.Builder(getParentActivity(), resourcesProvider);
                                    builder.setTitle("ExteraMax");
                                    builder.setMessage(tr("Полностью очистить ВСЕ сохранённые удалённые сообщения во всех чатах?","Completely clear ALL saved deleted messages across all chats?"));
                                    builder.setPositiveButton(tr("Очистить всё","Clear all"), (dialog, which) -> {
                                        dialog.dismiss();
                                        Main.clearAllDeletedData(() -> {
                                            reloadMessages();
                                        });
                                    });
                                    builder.setNegativeButton(tr("Отмена","Cancel"), (dialog, which) -> dialog.dismiss());
                                    org.telegram.ui.ActionBar.AlertDialog dlg = builder.create();
                                    showDialog(dlg);
                                    styleAlertDialogButtonsM3(dlg, dlgPal, true);
                                } catch (Throwable ignored) {}
                            }
                        }
                    });

                    String titleText = currentChat != null ? gs(currentChat, "title") : (currentUser != null ? ContactsController.formatName(gs(currentUser, "first_name"), gs(currentUser, "last_name")) : Main.tr("Удалённые сообщения", "Deleted messages"));
                    actionBar.setTitle(titleText);
                    actionBar.setSubtitle(Main.tr("Удалённые сообщения", "Deleted messages"));

                    try {
                        ActionBarMenu dmfMenu = actionBar.createMenu();
                        if (dmfMenu != null) {
                            ActionBarMenuItem dmfOtherItem = dmfMenu.addItem(10, resDrawable("ic_ab_other"));
                            if (dmfOtherItem != null) {
                                dmfOtherItem.addSubItem(11, resDrawable("msg_delete"), tr("Очистить все удалёнки","Clear ALL deleted"));
                            }
                        }
                    } catch (Throwable ignored) {}
                }

                contentView = new SizeNotifierFrameLayout(context);
                contentView.setOccupyStatusBar(!AndroidUtilities.isTablet());
                contentView.setBackgroundImage(Theme.getCachedWallpaper(), Theme.isWallpaperMotion());

                int topInset = ActionBar.getCurrentActionBarHeight() + (actionBar != null && actionBar.getOccupyStatusBar() ? AndroidUtilities.statusBarHeight : 0);
                int bottomInset = AndroidUtilities.dp(24) + getNavBarInset(context);

                chatListView = new RecyclerListView(context, resourcesProvider);
                chatListView.setClipChildren(false);
                chatListView.setClipToPadding(false);
                chatListView.setPadding(0, AndroidUtilities.dp(8) + topInset, 0, bottomInset);
                chatListView.setLayoutManager(new LinearLayoutManager(context));
                chatListView.setItemAnimator(null);

                adapter = new DeletedAdapter(context, did, getCurrentAccount(), resourcesProvider);
                chatListView.setAdapter(adapter);

                contentView.addView(chatListView, LayoutHelper.createFrame(-1, -1.0f));

                emptyView = new TextView(context);
                emptyView.setText(getStrCompat("NoResult", "NoResult"));
                emptyView.setTextColor(pal.onSurfaceVariant);
                emptyView.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 15);
                emptyView.setTypeface(AndroidUtilities.getTypeface("fonts/rmedium.ttf"));
                emptyView.setGravity(Gravity.CENTER);
                emptyView.setPadding(AndroidUtilities.dp(24), AndroidUtilities.dp(14), AndroidUtilities.dp(24), AndroidUtilities.dp(14));
                emptyView.setBackground(createM3Shape(pal.surfaceContainer, 24, 24, 0));
                emptyView.setElevation(0f);
                emptyView.setVisibility(View.GONE);
                contentView.addView(emptyView, LayoutHelper.createFrame(-2, -2, Gravity.CENTER, 24, 0, 24, 0));

                if (actionBar != null) {
                    contentView.addView(actionBar);
                }
                fragmentView = contentView;

                fragmentView.post(() -> reloadMessages());

                return fragmentView;
            } catch (Throwable t) {
                err("createView", new Exception(t));
                if (actionBar == null) {
                    try { actionBar = createActionBar(context); } catch (Throwable ignore) {}
                }
                fragmentView = new FrameLayout(context);
                return fragmentView;
            }
        }

        private void updateHeader(int messageCount) {
            if (actionBar == null) return;
            try {
                String titleText = currentChat != null ? gs(currentChat, "title") : (currentUser != null ? ContactsController.formatName(gs(currentUser, "first_name"), gs(currentUser, "last_name")) : Main.tr("Удалённые сообщения", "Deleted messages"));
                actionBar.setTitle(titleText);
                String sub = Main.tr("Удалённые сообщения", "Deleted messages");
                if (loadingMessages) {
                    sub = getStrCompat("Loading", "Loading");
                } else if (messageCount > 0) {
                    sub = sub + " (" + messageCount + ")";
                }
                actionBar.setSubtitle(sub);
            } catch (Throwable ignore) {}
        }

        private void reloadMessages() {
            if (adapter == null) return;
            loadingMessages = true;
            updateHeader(adapter.getMessageCount());
            if (emptyView != null) {
                emptyView.setText(getStrCompat("Loading", "Loading"));
                emptyView.setVisibility(adapter.getItemCount() == 0 ? View.VISIBLE : View.GONE);
            }
            final int gen = ++reloadGeneration;
            adapter.reloadAsync(did, () -> {
                if (gen != reloadGeneration) return;
                loadingMessages = false;
                updateHeader(adapter.getMessageCount());
                if (emptyView != null) {
                    emptyView.setText(getStrCompat("NoResult", "NoResult"));
                    emptyView.setVisibility(adapter.getItemCount() == 0 ? View.VISIBLE : View.GONE);
                }
            });
        }

        private void openProfile(long peerId) {
            Bundle args = new Bundle();
            if (peerId > 0) args.putLong("user_id", peerId);
            else if (peerId < 0) args.putLong("chat_id", -peerId);
            else return;
            presentFragment(new ProfileActivity(args));
        }

    }

    @SuppressWarnings({"rawtypes", "unchecked"})

    private static class DeletedAdapter extends RecyclerView.Adapter {

        private static final int VIEW_TYPE_DATE = 1;

        private static final int VIEW_TYPE_MESSAGE = 0;

        private final Context context;

        private final int currentAccount;

        private final long did;

        private final Theme.ResourcesProvider resourcesProvider;

        private static Object noOpDelegateProxy;

        private static Method setDelegateMethod;

        private static boolean delegateInitTried;

        private int loadGeneration;

        private final ArrayList<MessageObject> items = new ArrayList<>();

        private final ArrayList<MessageObject> rows = new ArrayList<>();

        DeletedAdapter(Context context, long did, int currentAccount, Theme.ResourcesProvider resourcesProvider) {

            this.context = context;

            this.did = did;

            this.currentAccount = currentAccount;

            this.resourcesProvider = resourcesProvider;

            setHasStableIds(false);

        }

        private static void attachNoOpDelegate(ChatMessageCell cell) {
            if (cell == null) return;
            try {
                if (!delegateInitTried) {
                    delegateInitTried = true;
                    Class<?> delCls = Class.forName("org.telegram.ui.Cells.ChatMessageCell$ChatMessageCellDelegate", false, ChatMessageCell.class.getClassLoader());
                    setDelegateMethod = ChatMessageCell.class.getMethod("setDelegate", delCls);
                    noOpDelegateProxy = Proxy.newProxyInstance(ChatMessageCell.class.getClassLoader(), new Class<?>[]{delCls}, (proxy, method, args) -> {
                        String name = method.getName();
                        if ("canDrawOutboundsContent".equals(name) || "doNotShowLoadingReply".equals(name)
                                || "shouldDrawAvatarOnlineStatus".equals(name) || "shouldRepeatSticker".equals(name)) {
                            return Boolean.TRUE;
                        }
                        Class<?> rt = method.getReturnType();
                        if (rt == Boolean.TYPE) return Boolean.FALSE;
                        if (rt == Integer.TYPE) return 0;
                        if (rt == Long.TYPE) return 0L;
                        if (rt == Float.TYPE) return 0.0f;
                        if (rt == Double.TYPE) return 0.0;
                        return null;
                    });
                }
                if (setDelegateMethod != null && noOpDelegateProxy != null) {
                    setDelegateMethod.invoke(cell, noOpDelegateProxy);
                }
            } catch (Throwable t) {
                err("attachNoOpDel", new Exception(t));
            }
        }

        int getMessageCount() { return items.size(); }

        void reloadAsync(long dialogId, Runnable onDone) {

            final int gen = ++loadGeneration;

            Main.runBg(() -> {

                final ArrayList<MessageObject> loadedItems = new ArrayList<>();

                try {

                List<VaultDb.DeletedItem> stored = db.getRemovedListPage(dialogId, 0, 500);

                int nowSec = (int) (System.currentTimeMillis() / 1000);

                int minValidDate = 1356998400; // 2013-01-01

                HashSet<Integer> seenMids = new HashSet<>();

                if (stored != null) {

                    for (VaultDb.DeletedItem item : stored) {

                        if (item.mid <= 0 || !seenMids.add(item.mid)) continue;

                        MessageObject mo = getMessage(currentAccount, dialogId, item.mid);

                        if (mo != null) {

                            loadedItems.add(mo);

                            continue;

                        }

                        Meta meta = parseData(item.text);

                        String displayText = meta.text != null && !meta.text.isEmpty() ? meta.text : "[deleted]";

                        if (displayText.equals("\u2709") || displayText.isEmpty()) continue;

                        int itemDate = meta.d > minValidDate ? meta.d : (item.ts > 1000000000000L ? (int) (item.ts / 1000) : (int) item.ts);

                        if (itemDate < minValidDate || itemDate > nowSec + 86400) itemDate = nowSec;

                        if (displayText != null && !displayText.isEmpty()) {

                            try {

                                Object fallback = newInst(CLS_TL_MESSAGE);

                                sf(fallback, "id", Integer.valueOf(item.mid));

                                sf(fallback, "message", displayText);

                                sf(fallback, "date", Integer.valueOf(itemDate));

                                sf(fallback, "flags", Integer.valueOf(2));

                                sf(fallback, "dialog_id", Long.valueOf(dialogId));

                                long senderId = meta.s != 0 ? meta.s : (dialogId > 0 ? dialogId : 0);

                                boolean isOut = meta.out == 1;

                                Object peer;
                                Object fromPeer;

                                if (isOut) {

                                    long myId = UserConfig.getInstance(currentAccount).getClientUserId();

                                    peer = newInst(CLS_PEER_USER);
                                    sf(peer, "user_id", Long.valueOf(myId));

                                    fromPeer = newInst(CLS_PEER_USER);
                                    sf(fromPeer, "user_id", Long.valueOf(myId));

                                    sf(fallback, "out", Boolean.TRUE);

                                } else if (senderId != 0) {

                                    if (senderId > 0) {

                                        peer = newInst(CLS_PEER_USER);
                                        sf(peer, "user_id", Long.valueOf(senderId));

                                        fromPeer = newInst(CLS_PEER_USER);
                                        sf(fromPeer, "user_id", Long.valueOf(senderId));

                                    } else {

                                        peer = newInst(CLS_PEER_CHAT);
                                        sf(peer, "chat_id", Long.valueOf(-senderId));

                                        fromPeer = newInst(CLS_PEER_CHAT);
                                        sf(fromPeer, "chat_id", Long.valueOf(-senderId));

                                    }

                                } else {

                                    peer = newInst(CLS_PEER_USER);
                                    sf(peer, "user_id", Long.valueOf(dialogId));

                                    fromPeer = newInst(CLS_PEER_USER);
                                    sf(fromPeer, "user_id", Long.valueOf(dialogId));

                                }

                                sf(fallback, "from_id", fromPeer);
                                sf(fallback, "peer_id", peer);

                                MessageObject fallbackObj = newMessageObjectCompat(currentAccount, fallback, false, false);

                                if (fallbackObj != null) {
                                    sf(getMessageOwnerCompat(fallbackObj), "dialog_id", Long.valueOf(dialogId));
                                    loadedItems.add(fallbackObj);
                                }

                            } catch (Throwable e) { err("delList", new Exception(e)); }

}

                        }

                    }

                    Set<Integer> memSet = deletedStore.get(Long.valueOf(dialogId));
                    if (memSet != null) {
                        for (Integer mid : memSet) {
                            if (mid != null && mid.intValue() > 0 && seenMids.add(mid)) {
                                MessageObject mo = getMessage(currentAccount, dialogId, mid.intValue());
                                if (mo != null) loadedItems.add(mo);
                            }
                        }
                    }
                    if (dialogId < 0) {
                        long altDid = (dialogId < -1000000000000L) ? -(-dialogId - 1000000000000L) : (-1000000000000L - (-dialogId));
                        Set<Integer> altSet = deletedStore.get(Long.valueOf(altDid));
                        if (altSet != null) {
                            for (Integer mid : altSet) {
                                if (mid != null && mid.intValue() > 0 && seenMids.add(mid)) {
                                    MessageObject mo = getMessage(currentAccount, dialogId, mid.intValue());
                                    if (mo == null) mo = getMessage(currentAccount, altDid, mid.intValue());
                                    if (mo != null) loadedItems.add(mo);
                                }
                            }
                        }
                    }

                    loadedItems.sort((a, b) -> {
                    int da = (a != null && a.messageOwner != null) ? a.messageOwner.date : 0;
                    int db = (b != null && b.messageOwner != null) ? b.messageOwner.date : 0;
                    return Integer.compare(da, db);
                });

                } catch (Throwable t) {

                    err("reloadDeletedAsync", new Exception(t));

                }

                final ArrayList<MessageObject> loadedRows = buildRows(loadedItems);

                AndroidUtilities.runOnUIThread(() -> {

                    try {

                        if (gen != loadGeneration) return;

                        items.clear();

                        items.addAll(loadedItems);

                        rows.clear();

                        rows.addAll(loadedRows);

                        notifyDataSetChanged();

                        if (onDone != null) onDone.run();

                    } catch (Throwable t) {

                        err("reloadDeletedUi", new Exception(t));

                    }

                });

            });

        }

        private ArrayList<MessageObject> buildRows(ArrayList<MessageObject> source) {

            ArrayList<MessageObject> result = new ArrayList<>();

            String prevKey = null;

            for (MessageObject item : source) {

                if (item == null || item.messageOwner == null) continue;

                String key = getDateKey(item);

                if (key != null && !key.equals(prevKey)) {

                    result.add(createDateObject(item.messageOwner.date));

                    prevKey = key;

                }

                result.add(item);

            }

            return result;

        }

        private String getDateKey(MessageObject mo) {

            if (mo == null || mo.messageOwner == null) return "";

            try {

                java.util.Calendar cal = new java.util.GregorianCalendar();

                cal.setTimeInMillis((long) mo.messageOwner.date * 1000);

                return cal.get(java.util.Calendar.YEAR) + "_" + cal.get(java.util.Calendar.DAY_OF_YEAR);

            } catch (Throwable t) {

                return "";

            }

        }

        private MessageObject createDateObject(int date) {

            Object dateMsg = newInst(CLS_TL_MESSAGE);

            sf(dateMsg, "message", LocaleController.formatDateChat(date));

            sf(dateMsg, "id", Integer.valueOf(0));

            sf(dateMsg, "date", Integer.valueOf(date));

            MessageObject dateObject = newMessageObjectCompat(currentAccount, dateMsg, false, false);

            if (dateObject != null) {

                dateObject.type = 10;

                setDateContentType(dateObject);

                dateObject.isDateObject = true;

            }

            return dateObject;

        }

        @Override public long getItemId(int position) {
            return position;
        }

        @Override public int getItemCount() { return rows.size(); }

        @Override public int getItemViewType(int position) {
            if (position < 0 || position >= rows.size()) return VIEW_TYPE_MESSAGE;
            MessageObject obj = rows.get(position);
            return (obj != null && obj.isDateObject) ? VIEW_TYPE_DATE : VIEW_TYPE_MESSAGE;
        }

        @Override
        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            try {
                View view;
                if (viewType == VIEW_TYPE_DATE) {
                    view = new org.telegram.ui.Cells.ChatActionCell(context, false, resourcesProvider) {
                        @Override
                        public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
                            try {
                                super.onMeasure(widthMeasureSpec, heightMeasureSpec);
                            } catch (Throwable t) {
                                err("dmDateMeasure", new Exception(t));
                                setMeasuredDimension(MeasureSpec.getSize(widthMeasureSpec), AndroidUtilities.dp(32));
                            }
                        }
                        @Override
                        public void onDraw(Canvas canvas) {
                            try {
                                super.onDraw(canvas);
                            } catch (Throwable t) {
                                err("dmDateDraw", new Exception(t));
                            }
                        }
                    };
                } else {
                    ChatMessageCell cell = new ChatMessageCell(context, currentAccount) {
                        @Override
                        public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
                            try {
                                super.onMeasure(widthMeasureSpec, heightMeasureSpec);
                            } catch (Throwable t) {
                                err("dmCellMeasure", new Exception(t));
                                setMeasuredDimension(MeasureSpec.getSize(widthMeasureSpec), AndroidUtilities.dp(48));
                            }
                        }
                        @Override
                        public void onLayout(boolean changed, int left, int top, int right, int bottom) {
                            try {
                                super.onLayout(changed, left, top, right, bottom);
                            } catch (Throwable t) {
                                err("dmCellLayout", new Exception(t));
                            }
                        }
                        @Override
                        public void onDraw(Canvas canvas) {
                            try {
                                super.onDraw(canvas);
                            } catch (Throwable t) {
                                err("dmCellDraw", new Exception(t));
                            }
                        }
                    };
                    attachNoOpDelegate(cell);
                    cell.setAllowAssistant(false);
                    view = cell;
                }
                view.setLayoutParams(new RecyclerView.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
                return new RecyclerListView.Holder(view);
            } catch (Throwable t) {
                err("onCreateViewHolder", new Exception(t));
                View fallback = new View(context);
                fallback.setLayoutParams(new RecyclerView.LayoutParams(1, 1));
                return new RecyclerListView.Holder(fallback);
            }
        }

        @Override
        public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
            try {
                if (position < 0 || position >= rows.size()) return;
                MessageObject current = rows.get(position);
                if (current == null) return;
                if (current.isDateObject) {
                    if (holder.itemView instanceof org.telegram.ui.Cells.ChatActionCell) {
                        org.telegram.ui.Cells.ChatActionCell actionCell = (org.telegram.ui.Cells.ChatActionCell) holder.itemView;
                        actionCell.setMessageObject(current);
                        actionCell.setAlpha(1.0f);
                    }
                    return;
                }
                if (!(holder.itemView instanceof ChatMessageCell)) return;
                ChatMessageCell cell = (ChatMessageCell) holder.itemView;
                boolean pinnedBottom = false;
                boolean pinnedTop = false;
                if (position < rows.size() - 1) {
                    MessageObject next = rows.get(position + 1);
                    if (next != null && next.isDateObject) next = null;
                    pinnedBottom = isSameGroup(current, next);
                }
                if (position > 0) {
                    MessageObject prev = rows.get(position - 1);
                    if (prev != null && prev.isDateObject) prev = null;
                    pinnedTop = isSameGroup(current, prev);
                }
                cell.setMessageObject(current, null, pinnedBottom, pinnedTop, false);
            } catch (Throwable t) {
                err("onBindViewHolder", new Exception(t));
            }
        }

        private boolean isSameGroup(MessageObject first, MessageObject second) {
            return first != null && second != null && first.messageOwner != null && second.messageOwner != null
                    && first.isOutOwner() == second.isOutOwner()
                    && first.getFromChatId() == second.getFromChatId()
                    && Math.abs(first.messageOwner.date - second.messageOwner.date) <= 300;
        }

    }

        public static class MessageHistoryFragment extends BaseFragment implements NotificationCenter.NotificationCenterDelegate {

        private long did;

        private int mid;

        private Object currentUser;

        private Object currentChat;

        private MessageObject currentMessageObject;

        private ChatAvatarContainer avatarContainer;

        private RecyclerListView chatListView;

        private HistoryAdapter adapter;

        private TextView emptyView;

        private SizeNotifierFrameLayout contentView;

        private Theme.ResourcesProvider resourcesProvider;

        private boolean loadingMessages;

        private int reloadGeneration;

        public static MessageHistoryFragment newInstance(long did, int mid) {

            MessageHistoryFragment f = new MessageHistoryFragment();

            Bundle b = new Bundle();

            b.putLong("did", did);

            b.putInt("mid", mid);

            f.arguments = b;

            return f;

        }

        @Override public boolean onFragmentCreate() {

            Bundle args = getArguments();

            if (args != null) {

                did = args.getLong("did");

                mid = args.getInt("mid");

            }

            try {

                currentMessageObject = Main.getMessage(getCurrentAccount(), did, mid);

                MessagesController mc = MessagesController.getInstance(getCurrentAccount());

                if (did > 0) currentUser = getUserCompat(mc, did);

                else if (did < 0) currentChat = getChatCompat(mc, -did);

            } catch (Exception ignore) {}

            NotificationCenter.getGlobalInstance().addObserver(this, NotificationCenter.emojiLoaded);

            NotificationCenter.getGlobalInstance().addObserver(this, NotificationCenter.didSetNewWallpapper);

            return super.onFragmentCreate();

        }

        @Override public void onFragmentDestroy() {

            NotificationCenter.getGlobalInstance().removeObserver(this, NotificationCenter.emojiLoaded);

            NotificationCenter.getGlobalInstance().removeObserver(this, NotificationCenter.didSetNewWallpapper);

            super.onFragmentDestroy();

        }

        @Override public void didReceivedNotification(int id, int account, Object... args) {

            if (id == NotificationCenter.emojiLoaded) {

                if (chatListView != null) chatListView.invalidateViews();

            } else if (id == NotificationCenter.didSetNewWallpapper) {

                if (contentView != null) contentView.setBackgroundImage(Theme.getCachedWallpaper(), Theme.isWallpaperMotion());

            }

        }

        @Override public View createView(Context context) {

            hasOwnBackground = true;

            Theme.createChatResources(context, false);

            resourcesProvider = getResourceProvider();

            final M3Palette pal = M3Palette.resolve(context);

            if (actionBar == null) {
                actionBar = createActionBar(context);
            }
            if (actionBar != null) {
                actionBar.setAddToContainer(false);
            }

            actionBar.setOccupyStatusBar(!AndroidUtilities.isTablet());

            actionBar.setBackButtonDrawable(new BackDrawable(false));

            actionBar.setAllowOverlayTitle(false);

            styleActionBarM3(actionBar, pal);

            actionBar.setActionBarMenuOnItemClick(new ActionBar.ActionBarMenuOnItemClick() {

                @Override public void onItemClick(int id) { if (id == -1) finishFragment(); }

            });

            actionBar.setTitle("");

            avatarContainer = new ChatAvatarContainer(context, (BaseFragment) null, false, resourcesProvider);

            avatarContainer.setOccupyStatusBar(!AndroidUtilities.isTablet());

            avatarContainer.setEnabled(false);

            actionBar.addView(avatarContainer, 0, LayoutHelper.createFrame(-2, -1.0f, 51, 56.0f, 0.0f, 40.0f, 0.0f));

            updateHeader(0);

            contentView = new SizeNotifierFrameLayout(context);

            contentView.setOccupyStatusBar(!AndroidUtilities.isTablet());

            contentView.setBackgroundImage(Theme.getCachedWallpaper(), Theme.isWallpaperMotion());

            int topInset = ActionBar.getCurrentActionBarHeight() + (actionBar.getOccupyStatusBar() ? AndroidUtilities.statusBarHeight : 0);

            chatListView = new RecyclerListView(context, resourcesProvider) {

                @Override public boolean drawChild(Canvas canvas, View child, long drawingTime) {

                    ChatMessageCell chatMessageCell;

                    org.telegram.messenger.ImageReceiver imageReceiver;

                    int cellBottom;

                    RecyclerView.ViewHolder prevHolder;

                    boolean result = super.drawChild(canvas, child, drawingTime);

                    if (!(child instanceof ChatMessageCell) || (imageReceiver = (chatMessageCell = (ChatMessageCell) child).getAvatarImage()) == null) return result;

                    int top = (int) child.getY();

                    if (chatMessageCell.drawPinnedBottom()) {

                        RecyclerView.ViewHolder holder = getChildViewHolder(child);

                        int position = holder != null ? holder.getAdapterPosition() : -1;

                        if (position >= 0) {

                            RecyclerView.ViewHolder nextHolder = findViewHolderForAdapterPosition(position + 1);

                            if (nextHolder != null) {

                                imageReceiver.setVisible(false, false);

                                return result;

                            }

                        }

                    }

                    float tx = chatMessageCell.getSlidingOffsetX() + chatMessageCell.getCheckBoxTranslation();

                    int y = ((int) child.getY()) + chatMessageCell.getLayoutHeight();

                    int maxY = getMeasuredHeight() - getPaddingBottom();

                    if (y > maxY) y = maxY;

                    if (chatMessageCell.drawPinnedTop()) {

                        RecyclerView.ViewHolder holder2 = getChildViewHolder(child);

                        int position2 = holder2 != null ? holder2.getAdapterPosition() : -1;

                        if (position2 >= 0) {

                            int tries = 0;

                            while (true) {

                                int tries2 = tries + 1;

                                if (tries < 20 && (prevHolder = findViewHolderForAdapterPosition(position2 - 1)) != null) {

                                    top = prevHolder.itemView.getTop();

                                    ChatMessageCell chatMessageCell2 = (ChatMessageCell) prevHolder.itemView;

                                    if (!(chatMessageCell2 instanceof ChatMessageCell)) break;

                                    ChatMessageCell prevCell = chatMessageCell2;

                                    if (!prevCell.drawPinnedTop()) break;

                                    position2--;

                                    tries = tries2;

                                } else break;

                            }

                        }

                    }

                    if (y - AndroidUtilities.dp(48.0f) < top) y = top + AndroidUtilities.dp(48.0f);

                    if (!chatMessageCell.drawPinnedBottom() && y > (cellBottom = (int) (chatMessageCell.getY() + chatMessageCell.getMeasuredHeight()))) {

                        y = cellBottom;

                    }

                    canvas.save();

                    if (tx != 0.0f) canvas.translate(tx, 0.0f);

                    imageReceiver.setImageY(y - AndroidUtilities.dp(44.0f));

                    imageReceiver.setAlpha(chatMessageCell.shouldDrawAlphaLayer() ? chatMessageCell.getAlpha() : 1.0f);

                    imageReceiver.setVisible(true, false);

                    imageReceiver.draw(canvas);

                    canvas.restore();

                    return result;

                }

            };

            chatListView.setClipChildren(false);

            chatListView.setClipToPadding(false);

            chatListView.setPadding(0, AndroidUtilities.dp(8) + topInset, 0, AndroidUtilities.dp(24) + getNavBarInset(context));

            chatListView.setLayoutManager(new LinearLayoutManager(context));

            chatListView.setItemAnimator(null);

            chatListView.setOnItemLongClickListener((view, position, x, y) -> showMessageMenu(view));

            adapter = new HistoryAdapter(context, currentChat, currentUser, resourcesProvider, getCurrentAccount());

            chatListView.setAdapter(adapter);

            contentView.addView(chatListView, LayoutHelper.createFrame(-1, -1.0f));

            emptyView = new TextView(context);

            emptyView.setText(getStrCompat("NoResult", "NoResult"));

            emptyView.setTextColor(pal.onSurfaceVariant);

            emptyView.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 15);

            emptyView.setTypeface(AndroidUtilities.getTypeface("fonts/rmedium.ttf"));

            emptyView.setGravity(Gravity.CENTER);

            emptyView.setPadding(AndroidUtilities.dp(24), AndroidUtilities.dp(14), AndroidUtilities.dp(24), AndroidUtilities.dp(14));

            emptyView.setBackground(createM3Shape(pal.surfaceContainer, 24, 24, 0));

            emptyView.setElevation(0f);

            emptyView.setVisibility(View.GONE);

            contentView.addView(emptyView, LayoutHelper.createFrame(-2, -2, Gravity.CENTER, 24, 0, 24, 0));

            contentView.addView(actionBar);

            fragmentView = contentView;

            fragmentView.post(() -> reloadMessages());

            return fragmentView;

        }

        private void updateHeader(int messageCount) {

            if (avatarContainer == null) return;

            if (currentChat != null) {

                avatarContainer.setTitle(gs(currentChat, "title"));

                setChatAvatarCompat(avatarContainer, currentChat);

            } else if (currentUser != null) {

                avatarContainer.setTitle(ContactsController.formatName(gs(currentUser, "first_name"), gs(currentUser, "last_name")));

                setUserAvatarCompat(avatarContainer, currentUser);

            } else {

                avatarContainer.setTitle(Main.tr("История изменений", "Edit history"));

            }

            if (loadingMessages) {

                avatarContainer.setSubtitle(getStrCompat("Loading", "Loading"));

            } else {

                String sub = Main.tr("История изменений", "Edit history");

                if (messageCount > 0) sub = sub + " (" + messageCount + ")";

                avatarContainer.setSubtitle(sub);

            }

        }

        private void reloadMessages() {

            if (adapter == null) return;

            loadingMessages = true;

            updateHeader(adapter.getMessageCount());

            if (emptyView != null) {

                emptyView.setText(getStrCompat("Loading", "Loading"));

                emptyView.setVisibility(adapter.getItemCount() == 0 ? View.VISIBLE : View.GONE);

            }

            final int gen = ++reloadGeneration;

            adapter.reloadAsync(did, mid, () -> {

                if (gen != reloadGeneration) return;

                loadingMessages = false;

                updateHeader(adapter.getMessageCount());

                if (emptyView != null) {

                    emptyView.setText(getStrCompat("NoResult", "NoResult"));

                    emptyView.setVisibility(adapter.getItemCount() == 0 ? View.VISIBLE : View.GONE);

                }

            });

        }

        private boolean showMessageMenu(View view) {

            if (view instanceof ChatMessageCell) {

                ChatMessageCell cell = (ChatMessageCell) view;

                final MessageObject mo = cell.getMessageObject();

                if (mo == null) return false;

                final CharSequence text = mo.messageText != null ? mo.messageText : (mo.messageOwner != null ? mo.messageOwner.message : null);

                ArrayList<String> items = new ArrayList<>();

                final ArrayList<Runnable> actions = new ArrayList<>();

                if (text != null && text.length() > 0) {

                    items.add(getStrCompat("Copy", "Copy"));

                    actions.add(() -> {

                        AndroidUtilities.addToClipboard(text);

                        try {

                            BulletinFactory.of(MessageHistoryFragment.this).createCopyBulletin(getStrCompat("TextCopied", "TextCopied")).show();

                        } catch (Throwable t) {

                            Toast.makeText(getParentActivity(), getStrCompat("TextCopied", "TextCopied"), Toast.LENGTH_SHORT).show();

                        }

                    });

                }

                if (!items.isEmpty()) {

                    org.telegram.ui.ActionBar.AlertDialog.Builder builder = new org.telegram.ui.ActionBar.AlertDialog.Builder(getParentActivity(), resourcesProvider);

                    builder.setItems(items.toArray(new CharSequence[0]), (dialog, which) -> {

                        if (which >= 0 && which < actions.size()) {

                            actions.get(which).run();

                        }

                    });

                    showDialog(builder.create());

                    return true;

                }

            }

            return false;

        }

        private void openProfile(long peerId) {

            Bundle args = new Bundle();

            if (peerId > 0) args.putLong("user_id", peerId);

            else if (peerId < 0) args.putLong("chat_id", -peerId);

            else return;

            presentFragment(new ProfileActivity(args));

        }

    }

    @SuppressWarnings({"rawtypes", "unchecked"})

    private static class HistoryAdapter extends RecyclerView.Adapter {

        private static final int VIEW_TYPE_DATE = 1;

        private static final int VIEW_TYPE_MESSAGE = 0;

        private final Context context;

        private final int currentAccount;

        private final Object currentChat;

        private final Object currentUser;

        private final Theme.ResourcesProvider resourcesProvider;

        private int loadGeneration;

        private final ArrayList<MessageObject> items = new ArrayList<>();

        private final ArrayList<MessageObject> rows = new ArrayList<>();

        HistoryAdapter(Context context, Object currentChat, Object currentUser, Theme.ResourcesProvider resourcesProvider, int currentAccount) {

            this.context = context;

            this.currentChat = currentChat;

            this.currentUser = currentUser;

            this.resourcesProvider = resourcesProvider;

            this.currentAccount = currentAccount;

            setHasStableIds(false);

        }

        int getMessageCount() { return items.size(); }

        private ArrayList<TLObject> loadVersionsFromPyVault(long did, int mid, Object template) {

            ArrayList<TLObject> list = new ArrayList<>();

            SQLiteDatabase db = null;
            Cursor c = null;

            try {

                File pyDb = new File(new File(ApplicationLoader.applicationContext.getFilesDir(), "exteramax"), "vault.db");

                if (pyDb.exists()) {

                    db = SQLiteDatabase.openDatabase(pyDb.getAbsolutePath(), null, SQLiteDatabase.OPEN_READONLY);

                    c = db.rawQuery("SELECT ver, timestamp, data, text FROM revisions WHERE dialog_id=? AND message_id=? ORDER BY ver ASC",

                            new String[]{String.valueOf(did), String.valueOf(mid)});

                    while (c.moveToNext()) {

                        int ver = c.getInt(0);

                        long ts = c.getLong(1);

                        String dataB64 = c.getString(2);

                        String text = c.getString(3);

                        TLObject msg = null;

                        if (dataB64 != null && !dataB64.isEmpty()) {

                            try {

                                byte[] bytes = Base64.decode(dataB64, Base64.DEFAULT);

                                msg = VaultDb.deser(bytes);

                            } catch (Exception ignore) {}

                        }

                        if (msg == null) {

                            Object fallback = newInst(CLS_TL_MESSAGE);

                            sf(fallback, "id", Integer.valueOf(mid));

                            sf(fallback, "dialog_id", Long.valueOf(did));

                            sf(fallback, "message", text != null ? text : "");

                            sf(fallback, "date", Integer.valueOf(ts > 0 ? (int) ts : (int) (System.currentTimeMillis() / 1000)));

                            if (template != null) {

                                sf(fallback, "from_id", gf(template, "from_id"));

                                sf(fallback, "peer_id", gf(template, "peer_id"));

                                sf(fallback, "out", Boolean.valueOf(gb(template, "out", false)));

                                sf(fallback, "flags", Integer.valueOf(gi(template, "flags", 0)));

                                sf(fallback, "media", gf(template, "media"));

                            }

                            msg = fallback instanceof TLObject ? (TLObject) fallback : null;

                        } else {

                            if (ts > 0 && gi(msg, "edit_date", 0) == 0 && ver > 0) {

                                sf(msg, "edit_date", Integer.valueOf((int) ts));

                            }

                        }

                        if (msg != null) list.add(msg);

                    }

                }

            } catch (Throwable t) {

            } finally {

                if (c != null) {
                    try { c.close(); } catch (Throwable ignored) {}
                }
                if (db != null) {
                    try { db.close(); } catch (Throwable ignored) {}
                }

            }

            return list;

        }

        void reloadAsync(final long did, final int mid, final Runnable onDone) {

            final int gen = ++loadGeneration;

            Main.runBg(() -> {

                MessageObject liveObj = Main.getMessage(currentAccount, did, mid);

                Object template = getMessageOwnerCompat(liveObj);

                ArrayList<TLObject> versions = Main.db.listVersionsOfEditedMessage(did, mid);

                ArrayList<TLObject> pyVersions = loadVersionsFromPyVault(did, mid, template);

                if (!pyVersions.isEmpty()) {

                    for (TLObject pv : pyVersions) {

                        boolean exists = false;

                        for (TLObject v : versions) {

                            String vt = gs(v, "message");
                            if (vt == null) vt = "";

                            String pvt = gs(pv, "message");
                            if (pvt == null) pvt = "";

                            if (vt.equals(pvt)) { exists = true; break; }

                        }

                        if (!exists) {

                            versions.add(pv);

                        }

                    }

                }

                final ArrayList<MessageObject> loadedItems = new ArrayList<>();

                for (TLObject v : versions) {

                    int ed = gi(v, "edit_date", 0);
                    if (ed != 0) sf(v, "date", Integer.valueOf(ed));

                    MessageObject moV = newMessageObjectCompat(currentAccount, v, false, false);
                    if (moV != null) loadedItems.add(moV);

                }

                Object liveMsg = getMessageOwnerCompat(liveObj);
                if (liveMsg != null) {

                    boolean alreadyIn = false;

                    for (TLObject v : versions) {

                        String vt = gs(v, "message");
                        if (vt == null) vt = "";

                        String lt = gs(liveMsg, "message");
                        if (lt == null) lt = "";

                        if (vt.equals(lt)) {

                            alreadyIn = true;

                            break;

                        }

                    }

                    if (!alreadyIn) {

                        int liveEd = gi(liveMsg, "edit_date", 0);
                        if (liveEd != 0) sf(liveMsg, "date", Integer.valueOf(liveEd));

                        MessageObject liveMo = newMessageObjectCompat(currentAccount, liveMsg, false, false);
                        if (liveMo != null) loadedItems.add(liveMo);

                    }

                }

                loadedItems.sort((a, b) -> Integer.compare(a.messageOwner.date, b.messageOwner.date));

                // Deduplicate identical adjacent versions

                ArrayList<MessageObject> deduped = new ArrayList<>();

                for (MessageObject mo : loadedItems) {

                    if (deduped.isEmpty()) {

                        deduped.add(mo);

                    } else {

                        MessageObject last = deduped.get(deduped.size() - 1);

                        String lastText = last.messageOwner != null && last.messageOwner.message != null ? last.messageOwner.message : "";

                        String curText = mo.messageOwner != null && mo.messageOwner.message != null ? mo.messageOwner.message : "";

                        boolean lastHasMedia = last.messageOwner != null && last.messageOwner.media != null;

                        boolean curHasMedia = mo.messageOwner != null && mo.messageOwner.media != null;

                        if (!lastText.equals(curText) || lastHasMedia != curHasMedia) {

                            deduped.add(mo);

                        }

                    }

                }

                final ArrayList<MessageObject> loadedRows = buildRows(deduped);

                final ArrayList<MessageObject> finalItems = new ArrayList<>(deduped);

                AndroidUtilities.runOnUIThread(() -> {

                    if (gen != loadGeneration) return;

                    items.clear();

                    items.addAll(finalItems);

                    rows.clear();

                    rows.addAll(loadedRows);

                    notifyDataSetChanged();

                    if (onDone != null) onDone.run();

                });

            });

        }

        private static ArrayList<String> tokenizeForDiff(String s) {
            ArrayList<String> tokens = new ArrayList<>();
            if (s == null || s.isEmpty()) return tokens;
            int n = s.length();
            int i = 0;
            while (i < n) {
                char c = s.charAt(i);
                if (c == '\n') {
                    tokens.add("\n");
                    i++;
                } else if (Character.isWhitespace(c)) {
                    int start = i;
                    while (i < n && s.charAt(i) != '\n' && Character.isWhitespace(s.charAt(i))) i++;
                    tokens.add(s.substring(start, i));
                } else {
                    int start = i;
                    while (i < n && !Character.isWhitespace(s.charAt(i))) i++;
                    tokens.add(s.substring(start, i));
                }
            }
            return tokens;
        }

        private static void appendStyledSpan(SpannableStringBuilder sb, String text, int op, int delBg, int delFg, int insBg, int insFg) {
            if (text == null || text.isEmpty()) return;
            int start = sb.length();
            sb.append(text);
            int end = sb.length();
            if (op == -1) {
                sb.setSpan(new android.text.style.BackgroundColorSpan(delBg), start, end, 33);
                sb.setSpan(new ForegroundColorSpan(delFg), start, end, 33);
                sb.setSpan(new android.text.style.StrikethroughSpan(), start, end, 33);
            } else if (op == 1) {
                sb.setSpan(new android.text.style.BackgroundColorSpan(insBg), start, end, 33);
                sb.setSpan(new ForegroundColorSpan(insFg), start, end, 33);
            }
        }

        private static SpannableStringBuilder buildDiffSpannable(String oldText, String newText) {
            if (oldText == null) oldText = "";
            if (newText == null) newText = "";
            if (oldText.equals(newText)) return null;

            boolean isDark = false;
            try {
                isDark = Theme.isCurrentThemeDark();
            } catch (Throwable ignored) {}
            int delBg = isDark ? 0x3DE53935 : 0x2AE53935;
            int delFg = isDark ? 0xFFFF8A80 : 0xFFC62828;
            int insBg = isDark ? 0x3D43A047 : 0x2A43A047;
            int insFg = isDark ? 0xFF81C784 : 0xFF2E7D32;

            // Common prefix & suffix by char so appending/removing inside a single word works cleanly
            int oldLen = oldText.length();
            int newLen = newText.length();
            int prefix = 0;
            int minLen = Math.min(oldLen, newLen);
            while (prefix < minLen && oldText.charAt(prefix) == newText.charAt(prefix)) {
                prefix++;
            }
            int suffix = 0;
            while (suffix < (minLen - prefix)
                    && oldText.charAt(oldLen - 1 - suffix) == newText.charAt(newLen - 1 - suffix)) {
                suffix++;
            }

            String prefixStr = prefix > 0 ? oldText.substring(0, prefix) : "";
            String suffixStr = suffix > 0 ? oldText.substring(oldLen - suffix) : "";
            String oldMid = oldText.substring(prefix, oldLen - suffix);
            String newMid = newText.substring(prefix, newLen - suffix);

            SpannableStringBuilder sb = new SpannableStringBuilder();
            appendStyledSpan(sb, prefixStr, 0, delBg, delFg, insBg, insFg);

            if (oldMid.isEmpty()) {
                appendStyledSpan(sb, newMid, 1, delBg, delFg, insBg, insFg);
            } else if (newMid.isEmpty()) {
                appendStyledSpan(sb, oldMid, -1, delBg, delFg, insBg, insFg);
            } else if ((long) oldMid.length() * (long) newMid.length() <= 160000L) {
                // Char-level LCS for clean inline word edits
                int n = oldMid.length();
                int m = newMid.length();
                int[][] dp = new int[n + 1][m + 1];
                for (int i = n - 1; i >= 0; i--) {
                    char ci = oldMid.charAt(i);
                    for (int j = m - 1; j >= 0; j--) {
                        if (ci == newMid.charAt(j)) {
                            dp[i][j] = dp[i + 1][j + 1] + 1;
                        } else {
                            dp[i][j] = Math.max(dp[i + 1][j], dp[i][j + 1]);
                        }
                    }
                }
                int i = 0, j = 0;
                int curOp = 0;
                StringBuilder buf = new StringBuilder();
                while (i < n && j < m) {
                    int op;
                    char ch;
                    if (oldMid.charAt(i) == newMid.charAt(j)) {
                        op = 0;
                        ch = oldMid.charAt(i++);
                        j++;
                    } else if (dp[i + 1][j] >= dp[i][j + 1]) {
                        op = -1;
                        ch = oldMid.charAt(i++);
                    } else {
                        op = 1;
                        ch = newMid.charAt(j++);
                    }
                    if (buf.length() > 0 && op != curOp) {
                        appendStyledSpan(sb, buf.toString(), curOp, delBg, delFg, insBg, insFg);
                        buf.setLength(0);
                    }
                    curOp = op;
                    buf.append(ch);
                }
                while (i < n) {
                    if (buf.length() > 0 && curOp != -1) {
                        appendStyledSpan(sb, buf.toString(), curOp, delBg, delFg, insBg, insFg);
                        buf.setLength(0);
                    }
                    curOp = -1;
                    buf.append(oldMid.charAt(i++));
                }
                while (j < m) {
                    if (buf.length() > 0 && curOp != 1) {
                        appendStyledSpan(sb, buf.toString(), curOp, delBg, delFg, insBg, insFg);
                        buf.setLength(0);
                    }
                    curOp = 1;
                    buf.append(newMid.charAt(j++));
                }
                if (buf.length() > 0) {
                    appendStyledSpan(sb, buf.toString(), curOp, delBg, delFg, insBg, insFg);
                }
            } else {
                // Fallback to word-level LCS for very long messages
                ArrayList<String> a = tokenizeForDiff(oldMid);
                ArrayList<String> b = tokenizeForDiff(newMid);
                int n = a.size();
                int m = b.size();
                if ((long) n * (long) m > 160000L) {
                    appendStyledSpan(sb, oldMid, -1, delBg, delFg, insBg, insFg);
                    appendStyledSpan(sb, newMid, 1, delBg, delFg, insBg, insFg);
                } else {
                    int[][] dp = new int[n + 1][m + 1];
                    for (int i = n - 1; i >= 0; i--) {
                        String ai = a.get(i);
                        for (int j = m - 1; j >= 0; j--) {
                            if (ai.equals(b.get(j))) {
                                dp[i][j] = dp[i + 1][j + 1] + 1;
                            } else {
                                dp[i][j] = Math.max(dp[i + 1][j], dp[i][j + 1]);
                            }
                        }
                    }
                    ArrayList<Integer> ops = new ArrayList<>();
                    ArrayList<String> vals = new ArrayList<>();
                    int i = 0, j = 0;
                    while (i < n && j < m) {
                        if (a.get(i).equals(b.get(j))) {
                            ops.add(0);
                            vals.add(a.get(i++));
                            j++;
                        } else if (dp[i + 1][j] >= dp[i][j + 1]) {
                            ops.add(-1);
                            vals.add(a.get(i++));
                        } else {
                            ops.add(1);
                            vals.add(b.get(j++));
                        }
                    }
                    while (i < n) { ops.add(-1); vals.add(a.get(i++)); }
                    while (j < m) { ops.add(1); vals.add(b.get(j++)); }
                    int idx = 0;
                    while (idx < ops.size()) {
                        int op = ops.get(idx).intValue();
                        StringBuilder chunk = new StringBuilder();
                        while (idx < ops.size() && ops.get(idx).intValue() == op) {
                            chunk.append(vals.get(idx++));
                        }
                        appendStyledSpan(sb, chunk.toString(), op, delBg, delFg, insBg, insFg);
                    }
                }
            }

            appendStyledSpan(sb, suffixStr, 0, delBg, delFg, insBg, insFg);
            return sb;
        }

        private ArrayList<MessageObject> buildRows(ArrayList<MessageObject> source) {

            ArrayList<MessageObject> result = new ArrayList<>();

            int count = source.size();

            SimpleDateFormat dateFormat = new SimpleDateFormat("d MMMM, HH:mm", Locale.getDefault());

            for (int i = 0; i < count; i++) {

                MessageObject item = source.get(i);

                int date = item.messageOwner != null ? item.messageOwner.date : 0;

                String timeStr = date > 0 ? dateFormat.format(new Date(((long) date) * 1000)) : "";

                String label;

                if (count == 1) {

                    label = Main.tr("Текущее сообщение", "Current message");

                } else if (i == 0) {

                    label = Main.tr("Оригинал", "Original");

                } else if (i == count - 1) {

                    label = Main.tr("Текущая версия", "Current version");

                } else {

                    label = Main.tr("Изменение ", "Edit ") + i;

                }

                if (!timeStr.isEmpty()) {

                    label = label + " · " + timeStr;

                }

                if (i > 0) {
                    try {
                        MessageObject prev = source.get(i - 1);
                        String prevText = (prev.messageOwner != null && prev.messageOwner.message != null) ? prev.messageOwner.message : "";
                        String curText = (item.messageOwner != null && item.messageOwner.message != null) ? item.messageOwner.message : "";
                        if (!prevText.equals(curText) && (item.caption == null || TextUtils.isEmpty(item.caption))) {
                            SpannableStringBuilder diff = buildDiffSpannable(prevText, curText);
                            if (diff != null) {
                                item.messageText = diff;
                                generateLayoutCompat(item);
                            }
                        }
                    } catch (Throwable ignored) {}
                }

                result.add(createHeaderObject(label, date));

                result.add(item);

            }

            return result;

        }

        private MessageObject createHeaderObject(String title, int date) {

            Object dateMsg = newInst(CLS_TL_MESSAGE);

            sf(dateMsg, "message", title);

            sf(dateMsg, "id", Integer.valueOf(0));

            sf(dateMsg, "date", Integer.valueOf(date));

            MessageObject dateObject = newMessageObjectCompat(currentAccount, dateMsg, false, false);

            if (dateObject != null) {

                dateObject.type = 10;

                setDateContentType(dateObject);

                dateObject.isDateObject = true;

            }

            return dateObject;

        }

        @Override public long getItemId(int position) {

            return position;

        }

        @Override public int getItemCount() { return rows.size(); }

        @Override public int getItemViewType(int position) {

            return rows.get(position).isDateObject ? VIEW_TYPE_DATE : VIEW_TYPE_MESSAGE;

        }

        @Override public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

            View view;

            if (viewType == VIEW_TYPE_DATE) {

                view = new org.telegram.ui.Cells.ChatActionCell(context, false, resourcesProvider);

            } else {

                ChatMessageCell cell = new ChatMessageCell(context, currentAccount);

                cell.setAllowAssistant(false);

                view = cell;

            }

            view.setLayoutParams(new RecyclerView.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

            return new RecyclerListView.Holder(view);

        }

        @Override public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {

            MessageObject current = rows.get(position);

            if (current.isDateObject) {

                org.telegram.ui.Cells.ChatActionCell actionCell = (org.telegram.ui.Cells.ChatActionCell) holder.itemView;

                actionCell.setMessageObject(current);

                actionCell.setAlpha(1.0f);

                return;

            }

            ((ChatMessageCell) holder.itemView).setMessageObject(current, null, false, false, false);

        }

    }

    public static String findAttachFile(long j, int i) {

        File attachDir = null;

        try {

            attachDir = getAttachDir();

        } catch (Exception e) {

        }

        if (attachDir != null && attachDir.isDirectory()) {

            String str = j + "_" + i + "_";

            File[] listFiles = attachDir.listFiles();

            if (listFiles == null) {

                return null;

            }

            for (File file : listFiles) {

                if (file.getName().startsWith(str) && file.length() > 0) {

                    return file.getAbsolutePath();

                }

            }

            return null;

        }

        return null;

    }

    private static File getAttachDir() {

        String string = "";

        try {

            if (cfg != null && (string = cfg.prefs().getString("custom_attach_dir", "")) != null && !string.isEmpty()) {

                File file = new File(string);

                if (file.isDirectory() || file.mkdirs()) {

                    ensureNomedia(file);

                    return file;

                }

            }

        } catch (Exception e) {

        }

        try {

            File file2 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), "ExteraMax");

            if (!file2.exists()) {

                file2.mkdirs();

            }

            if (file2.isDirectory()) {

                ensureNomedia(file2);

                return file2;

            }

        } catch (Exception e2) {

        }

        try {

            File file3 = new File(ApplicationLoader.applicationContext.getFilesDir(), "exteramax/attachments");

            if (!file3.exists()) {

                file3.mkdirs();

            }

            ensureNomedia(file3);

            return file3;

        } catch (Exception e3) {

            return null;

        }

    }

    private static void ensureNomedia(File file) {

        if (file == null) {

            return;

        }

        try {

            if (!file.exists()) {

                file.mkdirs();

            }

            File file2 = new File(file, ".nomedia");

            if (!file2.exists() && !file2.createNewFile()) {

                try {

                    new FileOutputStream(file2).close();

                } catch (Exception e) {

                    err("nomedia-fos", e);

                }

            }

        } catch (Exception e2) {

            err("nomedia", e2);

        }

    }

    public static void pyEnsureNomedia(String str) {

        if (str == null || str.isEmpty()) {

            return;

        }

        try {

            File file = new File(str);

            if (file.isDirectory()) {

                ensureNomedia(file);

            }

        } catch (Exception e) {

        }

    }

    private static void saveAttachments(long j, ArrayList<Integer> arrayList) {

        saveAttachments(j, arrayList, null);

    }

    

    public static void saveAttachments(final long j, ArrayList<Integer> arrayList, Map<Long, MessageObject> map) {

        if (arrayList == null || arrayList.isEmpty() || cfg == null || !cfg.b("save_attachments", false)) {

            return;

        }

        if (j > 0 && !cfg.b("save_attach_private", true)) return;

        if (j < 0) {

            try {

                long cid = -j;

                Object ch = getChatCompat(MessagesController.getInstance(UserConfig.selectedAccount), cid);

                if (ch != null) {

                    if ((gb(ch, "megagroup", false) || gb(ch, "gigagroup", false)) && !cfg.b("save_attach_groups", true)) return;

                    if (gb(ch, "broadcast", false) && !cfg.b("save_attach_channels", true)) return;

                }

            } catch (Exception e) {}

        }

        final ArrayList arrayList2 = new ArrayList(arrayList);

        final HashMap hashMap = map != null ? new HashMap(map) : null;

        ui(new Runnable() {

            @Override // java.lang.Runnable

            public final void run() {

                Main.lambda$saveAttachments$15(arrayList2, hashMap, j);

            }

        });

    }

    static void lambda$saveAttachments$15(ArrayList arrayList, Map map, long j) {

        MessageObject messageObject = null;

        try {

            Iterator it = arrayList.iterator();

            while (it.hasNext()) {

                int intValue = ((Integer) it.next()).intValue();

                if (map != null) {

                    try {

                        messageObject = (MessageObject) map.get(Long.valueOf(intValue));

                    } catch (Exception e) {

                    }

                } else {

                    messageObject = null;

                }

                if (messageObject == null) {

                    messageObject = findMessageInChat(j, intValue);

                }

                if (messageObject == null) {

                    messageObject = findMessageInController(intValue);

                }

                if (messageObject != null && messageObject.messageOwner != null) {

                    saveMediaFile(messageObject.messageOwner, j, intValue, messageObject);

                }

            }

        } catch (Exception e2) {

        }

    }

    private static void saveMediaFile(final Object message, final long j, final int i, final MessageObject messageObject) {

        if (message == null || gf(message, "media") == null || cfg == null || !cfg.b("save_attachments", false)) {

            return;

        }

        if (j > 0 && !cfg.b("save_attach_private", true)) return;

        if (j < 0) {

            try {

                long cid = -j;

                Object ch = getChatCompat(MessagesController.getInstance(UserConfig.selectedAccount), cid);

                if (ch != null) {

                    if ((gb(ch, "megagroup", false) || gb(ch, "gigagroup", false)) && !cfg.b("save_attach_groups", true)) return;

                    if (gb(ch, "broadcast", false) && !cfg.b("save_attach_channels", true)) return;

                }

            } catch (Exception e) {}

        }

        new Thread(new Runnable() {

            @Override // java.lang.Runnable

            public final void run() {

                Main.lambda$saveMediaFile$16(message, j, i, messageObject);

            }

        }).start();

    }

    static void lambda$saveMediaFile$16(Object message, long j, int i, MessageObject messageObject) {

        try {

            File attachDir = getAttachDir();

            if (attachDir == null) {

                return;

            }

            int i2 = UserConfig.selectedAccount;

            FileLoader fileLoader = FileLoader.getInstance(i2);

            File findLocalFile = findLocalFile(message, fileLoader);

            if (findLocalFile != null && findLocalFile.exists()) {

                // File already cached locally - copy synchronously and mark as saved

                File file = new File(attachDir, j + "_" + i + "_" + findLocalFile.getName());

                if (!file.exists()) {

                    copyFile(findLocalFile, file);

                }

                // Mark attachment as saved in vault

                if (Main.db != null) {

                    Main.db.markAttachmentSaved(j, i);

                }

                return;

            }

            

            // File not cached - start download with polling fallback

            // Prioritize synchronous copy for already-cached files (handled above).

            // For missing files, start download and poll with increasing intervals.

            startDownload(message, messageObject, i2, fileLoader);

            

            // Use polling with progressive delays (3s, 8s, 15s, then 30s final check)

            // This is more reliable than NotificationCenter listeners which have

            // different constant names across Telegram versions.

            int[] delays = {3000, 8000, 15000, 30000};

            for (int delayIdx = 0; delayIdx < delays.length; delayIdx++) {

                try {

                    Thread.sleep(delays[delayIdx]);

                    File foundFile = findLocalFile(message, fileLoader);

                    if (foundFile != null && foundFile.exists()) {

                        File targetFile = new File(attachDir, j + "_" + i + "_" + foundFile.getName());

                        if (!targetFile.exists()) {

                            copyFile(foundFile, targetFile);

                        }

                        if (Main.db != null) {

                            Main.db.markAttachmentSaved(j, i);

                        }

                        return;

                    }

                    // On the last delay, if file still not found, mark as missing

                    if (delayIdx == delays.length - 1 && Main.db != null) {

                        Main.db.markAttachmentMissing(j, i);

                    }

                } catch (InterruptedException e) {

                    if (Main.db != null) {

                        Main.db.markAttachmentMissing(j, i);

                    }

                    return;

                }

            }

        } catch (Exception e2) {

            if (Main.db != null) {

                Main.db.markAttachmentMissing(j, i);

            }

        }

    }

    private static File findLocalFile(Object message, FileLoader fileLoader) {
        Object media = message != null ? gf(message, "media") : null;
        if (media == null) {
            return null;
        }
        try {
            Object doc = gf(media, "document");
            if (doc != null) {
                File pathToAttach = getPathToAttachCompat(fileLoader, doc, false);
                if (pathToAttach != null && pathToAttach.exists()) {
                    return pathToAttach;
                }
                File pathToAttach2 = getPathToAttachCompat(fileLoader, doc, true);
                if (pathToAttach2 != null && pathToAttach2.exists()) {
                    return pathToAttach2;
                }
            }
            Object photo = gf(media, "photo");
            Object closestPhotoSizeWithSize = photo != null ? getClosestPhotoSizeCompat(gf(photo, "sizes"), AndroidUtilities.getPhotoSize()) : null;
            if (closestPhotoSizeWithSize != null) {
                File pathToAttach3 = getPathToAttachCompat(fileLoader, closestPhotoSizeWithSize, false);
                if (pathToAttach3 != null && pathToAttach3.exists()) {
                    return pathToAttach3;
                }
                File pathToAttach4 = getPathToAttachCompat(fileLoader, closestPhotoSizeWithSize, true);
                if (pathToAttach4 != null && pathToAttach4.exists()) {
                    return pathToAttach4;
                }
            }
        } catch (Exception e) {
        }
        return null;
    }

    private static void startDownload(Object message, MessageObject messageObject, int i, FileLoader fileLoader) {
        try {
            Object media = message != null ? gf(message, "media") : null;
            if (media == null) return;
            Object doc = gf(media, "document");
            if (doc != null) {
                if (messageObject != null) {
                    loadFileDocCompat(fileLoader, doc, messageObject, 1, 0);
                } else {
                    loadFileDocCompat(fileLoader, doc, newMessageObjectCompat(i, message, false, false), 1, 0);
                }
            } else {
                Object photo = gf(media, "photo");
                Object closestPhotoSizeWithSize = photo != null ? getClosestPhotoSizeCompat(gf(photo, "sizes"), AndroidUtilities.getPhotoSize()) : null;
                if (closestPhotoSizeWithSize != null) {
                    if (messageObject == null) {
                        messageObject = newMessageObjectCompat(i, message, false, false);
                    }
                    loadFileLocCompat(fileLoader, imgLocForPhotoCompat(closestPhotoSizeWithSize, photo), messageObject, null, 1, 0);
                }
            }
        } catch (Exception e) {
        }
    }

    

    public static MessageObject findMessageInChat(long j, int i) {

        BaseFragment lastFragment = null;

        try {

            lastFragment = LaunchActivity.getLastFragment();

        } catch (Exception e) {

        }

        if (!(lastFragment instanceof ChatActivity)) {

            return null;

        }

        try {

            Field declaredField = ChatActivity.class.getDeclaredField("messages");

            declaredField.setAccessible(true);

            Object obj = declaredField.get(lastFragment);

            if (obj instanceof ArrayList) {

                Iterator it = ((ArrayList) obj).iterator();

                while (it.hasNext()) {

                    Object next = it.next();

                    if (next instanceof MessageObject) {

                        MessageObject messageObject = (MessageObject) next;

                        if (messageObject.getId() == i && (messageObject.getDialogId() == j || (j != 0 && messageObject.getDialogId() == -j))) {

                            return messageObject;

                        }

                    }

                }

            }

            return null;

        } catch (Exception e) {

            return null;

        }

    }

    static Object mapGet(Object obj, int i) {

        if (obj == null) {

            return null;

        }

        try {

            Class<?> cls = obj.getClass();

            try {

                return cls.getMethod("get", Integer.TYPE).invoke(obj, Integer.valueOf(i));

            } catch (Exception e) {

                try {

                    return cls.getMethod("get", Object.class).invoke(obj, Integer.valueOf(i));

                } catch (Exception e2) {

                    return null;

                }

            }

        } catch (Exception e3) {

        }

        return null;

    }

    

    public static MessageObject findMessageInController(int i) {

        try {

            Object mapGet = mapGet(gf(MessagesController.getInstance(UserConfig.selectedAccount), "dialogMessagesByIds"), i);

            if (mapGet instanceof MessageObject) {

                return (MessageObject) mapGet;

            }

            return null;

        } catch (Exception e) {

            return null;

        }

    }

    private static File getFileFromMessage(MessageObject messageObject) {
        if (messageObject == null) {
            return null;
        }
        FileLoader fileLoader = null;
        Object message = null;
        try {
            fileLoader = FileLoader.getInstance(UserConfig.selectedAccount);
            message = getMessageOwnerCompat(messageObject);
        } catch (Exception e) {
        }
        if (message == null) {
            return null;
        }
        Object media = gf(message, "media");
        Object doc = media != null ? gf(media, "document") : null;
        if (doc != null) {
            File pathToAttach = getPathToAttachCompat(fileLoader, doc, false);
            if (pathToAttach != null && pathToAttach.exists()) {
                return pathToAttach;
            }
            File pathToAttach2 = getPathToAttachCompat(fileLoader, doc, true);
            if (pathToAttach2 != null && pathToAttach2.exists()) {
                return pathToAttach2;
            }
        }
        Object photo = media != null ? gf(media, "photo") : null;
        Object closestPhotoSizeWithSize = photo != null ? getClosestPhotoSizeCompat(gf(photo, "sizes"), AndroidUtilities.getPhotoSize()) : null;
        if (closestPhotoSizeWithSize != null) {
            File pathToAttach3 = getPathToAttachCompat(fileLoader, closestPhotoSizeWithSize, false);

            if (pathToAttach3 != null && pathToAttach3.exists()) {

                return pathToAttach3;

            }

            File pathToAttach4 = getPathToAttachCompat(fileLoader, closestPhotoSizeWithSize, true);

            if (pathToAttach4 != null) {

                if (pathToAttach4.exists()) {

                    return pathToAttach4;

                }

            }

        }

        return null;

    }

    private static void copyFile(File file, File file2) {

        try {

            FileInputStream fileInputStream = new FileInputStream(file);

            FileOutputStream fileOutputStream = new FileOutputStream(file2);

            byte[] bArr = new byte[8192];

            while (true) {

                int read = fileInputStream.read(bArr);

                if (read <= 0) {

                    fileInputStream.close();

                    fileOutputStream.close();

                    return;

                }

                fileOutputStream.write(bArr, 0, read);

            }

        } catch (Exception e) {

        }

    }

    private static void loadPresence() {

        if (cfg == null) {

            return;

        }

        try {

            JSONObject jSONObject = new JSONObject(cfg.prefs().getString("presence_data", "{}"));

            JSONArray optJSONArray = jSONObject.optJSONArray("tracked");

            presenceTracked.clear();

            if (optJSONArray != null) {

                for (int i = 0; i < optJSONArray.length(); i++) {

                    presenceTracked.add(Long.valueOf(optJSONArray.optLong(i)));

                }

            }

            JSONObject optJSONObject = jSONObject.optJSONObject("last_seen");

            presenceLastSeen.clear();

            if (optJSONObject != null) {

                Iterator<String> keys = optJSONObject.keys();

                while (keys.hasNext()) {

                    String next = keys.next();

                    presenceLastSeen.put(Long.valueOf(Long.parseLong(next)), Long.valueOf(optJSONObject.optLong(next)));

                }

            }

            JSONObject optJSONObject2 = jSONObject.optJSONObject("records");

            presenceRecords.clear();

            if (optJSONObject2 != null) {

                Iterator<String> keys2 = optJSONObject2.keys();

                while (keys2.hasNext()) {

                    String next2 = keys2.next();

                    long parseLong = Long.parseLong(next2);

                    JSONArray optJSONArray2 = optJSONObject2.optJSONArray(next2);

                    ArrayList<long[]> arrayList = new ArrayList<>();

                    if (optJSONArray2 != null) {

                        for (int i2 = 0; i2 < optJSONArray2.length(); i2++) {

                            JSONArray optJSONArray3 = optJSONArray2.optJSONArray(i2);

                            if (optJSONArray3 != null && optJSONArray3.length() >= 2) {

                                arrayList.add(new long[]{optJSONArray3.optLong(0), optJSONArray3.optLong(1)});

                            }

                        }

                    }

                    presenceRecords.put(Long.valueOf(parseLong), arrayList);

                }

            }

        } catch (Exception e) {

        }

    }

    private static void savePresence() {

        if (!presenceDirty || cfg == null) {

            return;

        }

        try {

            JSONObject jSONObject = new JSONObject();

            JSONArray jSONArray = new JSONArray();

            for (Long l : presenceTracked) {

                jSONArray.put(l);

            }

            jSONObject.put("tracked", jSONArray);

            JSONObject jSONObject2 = new JSONObject();

            for (Map.Entry<Long, Long> entry : presenceLastSeen.entrySet()) {

                jSONObject2.put(String.valueOf(entry.getKey()), entry.getValue());

            }

            jSONObject.put("last_seen", jSONObject2);

            JSONObject jSONObject3 = new JSONObject();

            for (Map.Entry<Long, ArrayList<long[]>> entry2 : presenceRecords.entrySet()) {

                JSONArray jSONArray2 = new JSONArray();

                Iterator<long[]> it = entry2.getValue().iterator();

                while (it.hasNext()) {

                    long[] next = it.next();

                    JSONArray jSONArray3 = new JSONArray();

                    jSONArray3.put(next[0]);

                    jSONArray3.put(next[1]);

                    jSONArray2.put(jSONArray3);

                }

                jSONObject3.put(String.valueOf(entry2.getKey()), jSONArray2);

            }

            jSONObject.put("records", jSONObject3);

            cfg.prefs().edit().putString("presence_data", jSONObject.toString()).apply();

            presenceDirty = false;

        } catch (Exception e) {

        }

    }

    

    public static void presenceTickInternal() {

        if (cfg.b("presence_track", false)) {

            long currentTimeMillis = System.currentTimeMillis() / 1000;

            int i = new int[]{30, 45, 60, 120}[Math.max(0, Math.min(cfg.i("presence_decay", 1), 3))];

            for (Map.Entry<Long, Long> entry : presenceLamp.entrySet()) {

                long longValue = entry.getKey().longValue();

                long longValue2 = entry.getValue().longValue();

                boolean z = currentTimeMillis - longValue2 < ((long) i);

                long[] jArr = presenceOpen.get(Long.valueOf(longValue));

                if (z) {

                    if (jArr == null) {

                        presenceOpen.put(Long.valueOf(longValue), new long[]{longValue2, longValue2});

                    } else {

                        jArr[1] = longValue2;

                    }

                } else if (jArr != null) {

                    ArrayList<long[]> arrayList = presenceRecords.get(Long.valueOf(longValue));

                    if (arrayList == null) {

                        arrayList = new ArrayList<>();

                        presenceRecords.put(Long.valueOf(longValue), arrayList);

                    }

                    arrayList.add(new long[]{jArr[0], jArr[1]});

                    presenceOpen.remove(Long.valueOf(longValue));

                    presenceDirty = true;

                }

            }

        }

        // tr("Сохранять последний онлайн","Save last online") пишет presenceLastSeen без трекера —

        // сбрасывать dirty на диск нужно и без presence_track.

        // savePresence строит JSON из потенциально тысяч записей — делаем это в

        // фоне, presenceTick живёт на главном потоке (H.postDelayed).

        if (presenceDirty && db != null && presenceSaveQueued.compareAndSet(false, true)) {

            db.postToDbThread(new Runnable() {

                @Override

                public void run() {

                    try {

                        savePresence();

                    } catch (Exception e) {

                    } finally {

                        presenceSaveQueued.set(false);

                    }

                }

            });

        }

    }

    

    private static final AtomicBoolean presenceSaveQueued = new AtomicBoolean(false);

    private static final AtomicBoolean presenceUiScheduled = new AtomicBoolean(false);

    private static final Runnable presenceUiNotify = new Runnable() {
        @Override
        public void run() {
            presenceUiScheduled.set(false);
            try {
                NotificationCenter.getInstance(UserConfig.selectedAccount).postNotificationName(NotificationCenter.updateInterfaces, 4);
            } catch (Throwable ignored) {}
        }
    };

    public static void presenceRemember(long j, long j2) {

        presenceLastSeen.put(Long.valueOf(j), Long.valueOf(j2));

        presenceLamp.put(Long.valueOf(j), Long.valueOf(j2));

        presenceDirty = true;

        try {
            if (presenceUiScheduled.compareAndSet(false, true)) {
                H.postDelayed(presenceUiNotify, 1200L);
            }
        } catch (Throwable ignored) {}

    }

    // Запись tr("когда пользователь был в сети","when user was online") — только если время свежее уже

    // зафиксированного (апдейты могут приходить не по порядку).

    public static void presenceRecord(long uid, long ts) {

        if (uid <= 0 || ts <= 0) {

            return;

        }

        try {
            long myId = UserConfig.getInstance(UserConfig.selectedAccount).getClientUserId();
            if (myId != 0 && uid == myId) return;
        } catch (Throwable ignored) {}

        Long prev = presenceLastSeen.get(Long.valueOf(uid));

        if (prev != null && prev.longValue() >= ts) {

            return;

        }

        try {
            long now = ConnectionsManager.getInstance(UserConfig.selectedAccount).getCurrentTime();
            if (now > 0 && ts > now + 300) ts = now;
        } catch (Throwable ignored) {}

        presenceRemember(uid, ts);

    }

    private static final ConcurrentHashMap<Class<?>, ConcurrentHashMap<String, Object>> FIELD_CACHE = new ConcurrentHashMap<>();

    private static final Object NO_FIELD = new Object();

    private static Field findField(Class<?> startCls, String name) {

        if (startCls == null || name == null) {

            return null;

        }

        ConcurrentHashMap<String, Object> classMap = FIELD_CACHE.get(startCls);

        if (classMap == null) {

            classMap = new ConcurrentHashMap<>();

            ConcurrentHashMap<String, Object> prev = FIELD_CACHE.putIfAbsent(startCls, classMap);

            if (prev != null) {

                classMap = prev;

            }

        }

        Object cached = classMap.get(name);

        if (cached != null) {

            return cached == NO_FIELD ? null : (Field) cached;

        }

        Field found = null;

        for (Class<?> cls = startCls; cls != null; cls = cls.getSuperclass()) {

            try {

                found = cls.getDeclaredField(name);

                found.setAccessible(true);

                break;

            } catch (NoSuchFieldException ignored) {}

        }

        classMap.put(name, found != null ? found : NO_FIELD);

        return found;

    }

    static void sf(Object obj, String str, Object obj2) {

        if (obj == null) {

            return;

        }

        try {

            Field declaredField = findField(obj.getClass(), str);

            if (declaredField == null) {

                return;

            }

            Class<?> t = declaredField.getType();

            if (obj2 instanceof Long && t == Long.TYPE) {

                declaredField.setLong(obj, ((Long) obj2).longValue());

            } else if (obj2 instanceof Integer && t == Integer.TYPE) {

                declaredField.setInt(obj, ((Integer) obj2).intValue());

            } else if (obj2 instanceof Boolean && t == Boolean.TYPE) {

                declaredField.setBoolean(obj, ((Boolean) obj2).booleanValue());

            } else {

                declaredField.set(obj, obj2);

            }

        } catch (Exception e2) {

        }

    }

    static void sfFlag(Object obj, String fieldName, Object value, int bitMask) {

        sf(obj, fieldName, value);

        try {

            Field flagsField = findField(obj.getClass(), "flags");

            if (flagsField == null) {

                return;

            }

            int flags = flagsField.getInt(obj);

            if (value instanceof Boolean) {

                flags = ((Boolean) value).booleanValue() ? (flags | bitMask) : (flags & ~bitMask);

            } else if (value instanceof Integer) {

                int intVal = ((Integer) value).intValue();

                flags = (intVal != 0) ? (flags | bitMask) : (flags & ~bitMask);

            } else if (value instanceof Long) {

                long longVal = ((Long) value).longValue();

                flags = (longVal != 0) ? (flags | bitMask) : (flags & ~bitMask);

            } else {

                flags = (value != null) ? (flags | bitMask) : (flags & ~bitMask);

            }

            flagsField.setInt(obj, flags);

        } catch (Exception e) {

        }

    }

    static Object gf(Object obj, String str) {

        if (obj == null) {

            return null;

        }

        try {

            Field declaredField = findField(obj.getClass(), str);

            return declaredField != null ? declaredField.get(obj) : null;

        } catch (Exception e2) {

            return null;

        }

    }

    static long peer2did(Object peer) {

        if (peer == null) {

            return 0L;

        }

        long pUid = gl(peer, "user_id", 0L);
        if (pUid != 0) {
            return pUid;
        }
        long pCid = gl(peer, "chat_id", 0L);
        if (pCid != 0) {
            return -pCid;
        }
        long pChid = gl(peer, "channel_id", 0L);
        if (pChid != 0) {
            return -pChid;
        }

        return 0L;

    }

    

    public static class Config {

        private static final Map<String, String> TAB_OF = new HashMap();

        private static final Object NULL_STR = new Object();

        private final Map<String, Object> c = new ConcurrentHashMap();

        private final SharedPreferences p;

        static {

            String[] ghostKeys = {"ghost_mode", "ghost_no_online", "ghost_immediate_offline", "ghost_no_typing", "ghost_no_read", "ghost_no_read_stories", "read_on_action", "use_scheduled", "silent_send", "story_when_ghost_on", "story_when_ghost_off", "drawer_ghost_btn", "local_read_msgs", "local_read_private", "local_read_groups", "local_read_channels", "local_read_stories"};
            for (String key : ghostKeys) {
                TAB_OF.put(key, "tab_ghost");
            }

            String[] spyKeys = {"keep_app_alive", "save_deleted", "save_edits", "save_bot_chats", "presence_track", "save_last_online", "track_own_deletions", "del_show_mark", "del_use_icon", "del_custom_label", "del_color", "del_show_opacity", "del_opacity_level", "save_attachments", "save_attach_private", "save_attach_groups", "save_attach_channels", "max_folder_size", "auto_cleanup_age", "presence_only_hidden", "presence_decay"};
            for (String key : spyKeys) {
                TAB_OF.put(key, "tab_spy");
            }

            String[] hackerKeys = {"hide_ads", "hide_feed_ads", "no_forward_limit", "fake_premium", "keep_once", "allow_screenshots", "bypass_noforward", "fwd_mode", "bypass_story_save", "gif_reuploader"};
            for (String key : hackerKeys) {
                TAB_OF.put(key, "tab_hacker");
            }

        }

        Config(Context context) {

            this.p = context.getSharedPreferences(Main.PREFS, 0);

        }

        private String tabOf(String str) {

            String str2 = TAB_OF.get(str);

            if (str2 == null) {

                return null;

            }

            Object tv = this.c.get(str2);

            boolean enabled;

            if (tv instanceof Boolean) {

                enabled = ((Boolean) tv).booleanValue();

            } else {

                enabled = this.p.getBoolean(str2, true);

                this.c.put(str2, Boolean.valueOf(enabled));

            }

            return enabled ? null : str2;

        }

        public boolean b(String str, boolean z) {

            if (tabOf(str) != null) {

                return false;

            }

            Object obj = this.c.get(str);

            if (obj instanceof Boolean) {

                return ((Boolean) obj).booleanValue();

            }

            boolean z2 = this.p.getBoolean(str, z);

            this.c.put(str, Boolean.valueOf(z2));

            return z2;

        }

        public void set(String str, boolean z) {

            this.c.put(str, Boolean.valueOf(z));

            this.c.remove("__m:" + str);

            this.p.edit().putBoolean(str, z).apply();

        }

        public int i(String str, int i) {

            if (tabOf(str) != null) {

                return 0;

            }

            Object obj = this.c.get(str);

            if (obj instanceof Integer) {

                return ((Integer) obj).intValue();

            }

            int i2 = this.p.getInt(str, i);

            this.c.put(str, Integer.valueOf(i2));

            return i2;

        }

        public int mode(String str, int def) {

            if (tabOf(str) != null) {

                return 0;

            }

            String ck = "__m:" + str;

            Object obj = this.c.get(ck);

            if (obj instanceof Integer) {

                return ((Integer) obj).intValue();

            }

            int res = def;

            try {

                res = this.p.getInt(str, def);

            } catch (ClassCastException e) {

                try {

                    res = this.p.getBoolean(str, def != 0) ? 1 : 0;

                } catch (Throwable ignored) {}

            }

            this.c.put(ck, Integer.valueOf(res));

            return res;

        }

        public boolean factive(String str, int def) {

            int m = mode(str, def);

            return m == 2 || (m == 1 && isGhost());

        }

        public void set(String str, int i) {

            this.c.put(str, Integer.valueOf(i));

            this.c.put("__m:" + str, Integer.valueOf(i));

            this.p.edit().putInt(str, i).apply();

        }

        public String s(String str, String str2) {

            if (tabOf(str) != null) {

                return "";

            }

            String ck = "__s:" + str;

            Object obj = this.c.get(ck);

            if (obj == NULL_STR) {

                return str2;

            }

            if (obj instanceof String) {

                return (String) obj;

            }

            String val = this.p.getString(str, null);

            this.c.put(ck, val != null ? val : NULL_STR);

            return val != null ? val : str2;

        }

        boolean isGhost() {

            return b("ghost_mode", false);

        }

        public void flush() {

            this.c.clear();

        }

        public SharedPreferences prefs() {

            return this.p;

        }

    }

    public static void pyFlushConfig() {

        if (cfg != null) {

            cfg.flush();

            updateKeepAlive();

            if (hm != null) {

                hm.ensureDynamicHooks();

            }

            try {

                android.content.SharedPreferences prefs = ApplicationLoader.applicationContext.getSharedPreferences(PREFS, 0);

                if (prefs.getBoolean("open_del_cust", false)) {

                    prefs.edit().putBoolean("open_del_cust", false).apply();

                    showDeletedCustomize();

                }

            } catch (Throwable t) {

                Log.e(TAG, "[pyFlush] " + t.getMessage(), t);

            }

        }

    }

    public static void pySyncFilters(String str) {

        try {

            if (hm != null) {

                hm.handleSyncFilters(str);

            }

        } catch (Exception e) {

            err("syncF2", e);

        }

    }

    private static boolean ownDelSkip() {

        try {

            if (cfg != null) {

                return cfg.prefs().getBoolean("track_own_deletions", false);

            }

            return false;

        } catch (Exception e) {

            return false;

        }

    }

    

    public static class VaultDb {

        private final DbHelper helper;

        private final Set<Long> rem = ConcurrentHashMap.newKeySet();

        private final Map<Long, Long> remTsCache = new ConcurrentHashMap<>();

        private final Set<Long> readWhitelist = ConcurrentHashMap.newKeySet();

        private final Set<String> editedKeys = ConcurrentHashMap.newKeySet();

        private final ArrayList<String> regex = new ArrayList<>();

        private final HandlerThread dbThread;

        private final Handler dbHandler;

        VaultDb(Context context) {

            this.helper = new DbHelper(context, new File(context.getFilesDir(), "exteramax.db").getAbsolutePath());

            dbThread = new HandlerThread("exteramax_db");

            dbThread.start();

            dbHandler = new Handler(dbThread.getLooper());

            postToDbThread(new Runnable() {
                @Override
                public void run() {
                    ensureColumns();
                    loadKeys();
                }
            });

        }

        public void close() {
            try { dbHandler.removeCallbacksAndMessages(null); } catch (Throwable ignored) {}
            try { dbThread.quitSafely(); } catch (Throwable ignored) {}
            try { helper.close(); } catch (Throwable ignored) {}
        }

        void postToDbThread(Runnable r) { dbHandler.post(r); }

        public void saveChannelTitle(final int account, final long chatId, final String oldTitle, final String newTitle, final long ts) {
            if (chatId <= 0L || newTitle == null || newTitle.isEmpty()) return;
            postToDbThread(new Runnable() {
                @Override
                public void run() {
                    try {
                        SQLiteDatabase writable = VaultDb.this.helper.getWritableDatabase();
                        ContentValues cv = new ContentValues();
                        cv.put("chat_id", Long.valueOf(chatId));
                        cv.put("old_title", oldTitle != null ? oldTitle : "");
                        cv.put("new_title", newTitle);
                        cv.put("ts", Long.valueOf(ts));
                        cv.put("account", Integer.valueOf(account));
                        writable.insert("channel_titles", null, cv);
                    } catch (Throwable ignored) {}
                }
            });
        }

        public void loadChannelTitles() {
            try {
                SQLiteDatabase writable = this.helper.getWritableDatabase();
                writable.execSQL("CREATE TABLE IF NOT EXISTS channel_titles(id INTEGER PRIMARY KEY AUTOINCREMENT, chat_id INTEGER NOT NULL, old_title TEXT NOT NULL DEFAULT '', new_title TEXT NOT NULL, ts INTEGER NOT NULL, account INTEGER NOT NULL DEFAULT -1)");
                Cursor c = writable.rawQuery("SELECT chat_id, old_title, new_title, ts FROM channel_titles ORDER BY id ASC", null);
                while (c.moveToNext()) {
                    long cid = c.getLong(0);
                    String oldT = c.getString(1);
                    String newT = c.getString(2);
                    long ts = c.getLong(3);
                    if (cid > 0L && newT != null && !newT.isEmpty()) {
                        Main.channelLastTitle.put(Long.valueOf(cid), newT);
                        if (oldT != null && !oldT.isEmpty() && !oldT.equals(newT)) {
                            Main.appendChannelRenameCache(cid, oldT, newT, ts);
                        }
                    }
                }
                c.close();
            } catch (Throwable ignored) {}
        }

        public ArrayList<String[]> listChannelRenames(int account, int limit) {
            ArrayList<String[]> res = new ArrayList<>();
            try {
                SQLiteDatabase readable = this.helper.getReadableDatabase();
                Cursor c = readable.rawQuery("SELECT chat_id, old_title, new_title, ts, account FROM channel_titles WHERE old_title != '' AND (account = ? OR account = -1) ORDER BY id DESC LIMIT " + Math.max(1, limit), new String[]{String.valueOf(account)});
                while (c.moveToNext()) {
                    res.add(new String[]{String.valueOf(c.getLong(0)), c.getString(1), c.getString(2), String.valueOf(c.getLong(3)), String.valueOf(c.getInt(4))});
                }
                c.close();
            } catch (Throwable ignored) {}
            return res;
        }

        public void clearChannelTitles(final int account) {
            postToDbThread(new Runnable() {
                @Override
                public void run() {
                    try {
                        VaultDb.this.helper.getWritableDatabase().delete("channel_titles", "account = ? OR account = -1", new String[]{String.valueOf(account)});
                    } catch (Throwable ignored) {}
                }
            });
        }

        public void saveReadDate(final long did, final int mid, final int readDate) {
            if (did == 0 || mid <= 0 || readDate <= 0) return;
            postToDbThread(new Runnable() {
                @Override
                public void run() {
                    try {
                        SQLiteDatabase db = VaultDb.this.helper.getWritableDatabase();
                        ContentValues cv = new ContentValues();
                        cv.put("did", Long.valueOf(did));
                        cv.put("mid", Integer.valueOf(mid));
                        cv.put("read_date", Integer.valueOf(readDate));
                        db.insertWithOnConflict("read_dates", null, cv, SQLiteDatabase.CONFLICT_REPLACE);
                    } catch (Throwable t) {}
                }
            });
        }

        public int getReadDate(long did, int mid) {
            if (did == 0 || mid <= 0) return 0;
            try {
                SQLiteDatabase db = this.helper.getReadableDatabase();
                Cursor c = db.rawQuery("SELECT read_date FROM read_dates WHERE did=? AND mid=?", new String[]{String.valueOf(did), String.valueOf(mid)});
                int res = 0;
                if (c != null) {
                    if (c.moveToNext()) {
                        res = c.getInt(0);
                    }
                    c.close();
                }
                return res;
            } catch (Throwable t) {
                return 0;
            }
        }

        private void ensureColumns() {

            if (Main.cfg != null && Main.cfg.b("db_cols_v11_ok", false)) {

                return;

            }

            boolean z;

            try {

                SQLiteDatabase writableDatabase = this.helper.getWritableDatabase();

                Cursor rawQuery = writableDatabase.rawQuery("PRAGMA table_info(deleted_keys)", null);

                while (true) {

                    if (!rawQuery.moveToNext()) {

                        z = false;

                        break;

                    }

                    z = true;

                    if ("data".equals(rawQuery.getString(1))) {

                        break;

                    }

                }

                rawQuery.close();

                if (!z) {

                    writableDatabase.execSQL("ALTER TABLE deleted_keys ADD COLUMN data TEXT");

                }

                // Ensure attachment_saved column exists

                Cursor rawQuery2 = writableDatabase.rawQuery("PRAGMA table_info(deleted_keys)", null);

                boolean hasAttachmentSaved = false;

                while (rawQuery2.moveToNext()) {

                    if ("attachment_saved".equals(rawQuery2.getString(1))) {

                        hasAttachmentSaved = true;

                        break;

                    }

                }

                rawQuery2.close();

                if (!hasAttachmentSaved) {
                    writableDatabase.execSQL("ALTER TABLE deleted_keys ADD COLUMN attachment_saved INTEGER NOT NULL DEFAULT 0");
                }
                writableDatabase.execSQL("CREATE TABLE IF NOT EXISTS shadowban(uid INTEGER PRIMARY KEY, hide_dialog INTEGER NOT NULL DEFAULT 0, hide_groups INTEGER NOT NULL DEFAULT 1)");
                writableDatabase.execSQL("CREATE TABLE IF NOT EXISTS dialog_exclusions(did INTEGER PRIMARY KEY, reading INTEGER NOT NULL DEFAULT 0, typing INTEGER NOT NULL DEFAULT 0)");
                writableDatabase.execSQL("CREATE TABLE IF NOT EXISTS channel_titles(id INTEGER PRIMARY KEY AUTOINCREMENT, chat_id INTEGER NOT NULL, old_title TEXT NOT NULL DEFAULT '', new_title TEXT NOT NULL, ts INTEGER NOT NULL, account INTEGER NOT NULL DEFAULT -1)");
                writableDatabase.execSQL("CREATE INDEX IF NOT EXISTS idx_channel_titles_chat ON channel_titles(chat_id, ts)");
                Cursor cChCols = writableDatabase.rawQuery("PRAGMA table_info(channel_titles)", null);
                boolean hasChAccount = false;
                while (cChCols.moveToNext()) {
                    if ("account".equals(cChCols.getString(1))) {
                        hasChAccount = true;
                        break;
                    }
                }
                cChCols.close();
                if (!hasChAccount) {
                    writableDatabase.execSQL("ALTER TABLE channel_titles ADD COLUMN account INTEGER NOT NULL DEFAULT -1");
                }
                if (Main.cfg != null) {
                    Main.cfg.set("db_cols_v11_ok", true);
                }

            } catch (Exception e) {

            }

        }

        private void loadKeys() {

            try {

                SQLiteDatabase writableDatabase = this.helper.getWritableDatabase();

                if (!Main.cfg.b("db_cleanup_v4_done", false)) {
                    try {
                        writableDatabase.delete("deleted_keys", null, null);
                        Main.deletedStore.clear();
                        this.rem.clear();
                        this.remTsCache.clear();
                        Main.cfg.set("db_cleanup_v4_done", true);
                        Log.i(TAG, "Purged corrupted legacy deleted_keys database v4");
                    } catch (Throwable t) {}
                }

                boolean hasBadRows = false;
                Main.deletedStore.clear();
                Cursor rawQuery = writableDatabase.rawQuery("SELECT did,mid,ts FROM deleted_keys", null);
                while (rawQuery.moveToNext()) {
                    long d = rawQuery.getLong(0);
                    int m = rawQuery.getInt(1);
                    if (d == 0L || m <= 0) {
                        hasBadRows = true;
                        continue;
                    }
                    long k = pk(d, m);
                    this.rem.add(Long.valueOf(k));
                    this.remTsCache.put(Long.valueOf(k), Long.valueOf(rawQuery.getLong(2)));
                    Main.getDeletedIds(d).add(Integer.valueOf(m));
                }
                rawQuery.close();
                if (hasBadRows) {
                    postToDbThread(() -> {
                        try {
                            this.helper.getWritableDatabase().delete("deleted_keys", "did=0 OR mid<=0", null);
                        } catch (Throwable ignored) {}
                    });
                }

                Main.ShadowbanStore.map.clear();
                try {
                    Cursor rawSb = writableDatabase.rawQuery("SELECT uid, hide_dialog, hide_groups FROM shadowban", null);
                    while (rawSb.moveToNext()) {
                        long u = rawSb.getLong(0);
                        boolean hd = rawSb.getInt(1) == 1;
                        boolean hg = rawSb.getInt(2) == 1;
                        Main.ShadowbanStore.map.put(Long.valueOf(u), new Main.ShadowbanEntry(u, hd, hg));
                    }
                    rawSb.close();
                } catch (Exception e) {}

                Main.ExclusionsStore.map.clear();
                try {
                    Cursor rawExc = writableDatabase.rawQuery("SELECT did, reading, typing FROM dialog_exclusions", null);
                    while (rawExc.moveToNext()) {
                        long d = rawExc.getLong(0);
                        int r = rawExc.getInt(1);
                        int t = rawExc.getInt(2);
                        Main.ExclusionsStore.map.put(Long.valueOf(d), new Main.DialogExclusion(d, r, t));
                    }
                    rawExc.close();
                } catch (Exception e) {}

                Cursor rawQuery2 = writableDatabase.rawQuery("SELECT did FROM exception_users WHERE exception_reading=1", null);
                while (rawQuery2.moveToNext()) {
                    this.readWhitelist.add(Long.valueOf(rawQuery2.getLong(0)));
                }
                rawQuery2.close();

                ArrayList<String> rxList = new ArrayList<>();
                Cursor rawQuery3 = writableDatabase.rawQuery("SELECT regex FROM regex_filters ORDER BY rowid ASC", null);
                while (rawQuery3.moveToNext()) {
                    String r = rawQuery3.getString(0);
                    this.regex.add(r);
                    rxList.add(r);
                }
                rawQuery3.close();
                Main.RegexFiltersStore.load(rxList);
                this.editedKeys.clear();
                Cursor rawEdits = null;
                try {
                    rawEdits = writableDatabase.rawQuery("SELECT DISTINCT did, mid FROM message_edits WHERE ver > 0", null);
                    while (rawEdits.moveToNext()) {
                        this.editedKeys.add(rawEdits.getLong(0) + ":" + rawEdits.getInt(1));
                    }
                } catch (Exception ignored) {
                } finally {
                    if (rawEdits != null) {
                        try { rawEdits.close(); } catch (Throwable ignored) {}
                    }
                }
                if ((!Main.deletedStore.isEmpty() || !Main.ShadowbanStore.isEmpty() || !Main.RegexFiltersStore.isEmpty()) && Main.hm != null) {
                    Main.hm.ensureDynamicHooks();
                }

            } catch (Exception e) {

            }

        }

        private static long pk(long j, int i) {

            return (j << 32) ^ (i & 4294967295L);

        }

        public boolean isRem(long j, int i) {
            return Main.isDeletedMsg(j, i);
        }

        public boolean isRem(MessageObject messageObject) {
            return messageObject != null && Main.isDeletedMsg(messageObject);
        }

        public Map<Long, ArrayList<Integer>> getAllDeletedByDialog() {
            Map<Long, ArrayList<Integer>> result = new HashMap<>();
            try {
                Cursor c = this.helper.getReadableDatabase().rawQuery("SELECT did, mid FROM deleted_keys", null);
                if (c != null) {
                    while (c.moveToNext()) {
                        long d = c.getLong(0);
                        int m = c.getInt(1);
                        ArrayList<Integer> list = result.get(d);
                        if (list == null) {
                            list = new ArrayList<>();
                            result.put(d, list);
                        }
                        list.add(m);
                    }
                    c.close();
                }
            } catch (Throwable t) {
                Main.err("getAllDeletedByDialog", new Exception(t));
            }
            return result;
        }

        public String exportAllDeletedJson() {
            JSONArray arr = new JSONArray();
            try {
                Cursor c = this.helper.getReadableDatabase().rawQuery("SELECT did, mid, ts, data, attachment_saved FROM deleted_keys", null);
                if (c != null) {
                    while (c.moveToNext()) {
                        JSONArray row = new JSONArray();
                        row.put(c.getLong(0));
                        row.put(c.getInt(1));
                        row.put(c.getLong(2));
                        row.put(c.isNull(3) ? "" : c.getString(3));
                        row.put(c.getInt(4));
                        arr.put(row);
                    }
                    c.close();
                }
            } catch (Throwable t) {
                Main.err("exportDel", new Exception(t));
            }
            return arr.toString();
        }

        public int importAllDeletedJson(String jsonStr) {
            if (jsonStr == null || jsonStr.isEmpty()) return 0;
            int count = 0;
            SQLiteDatabase d = null;
            try {
                JSONArray arr = new JSONArray(jsonStr);
                d = this.helper.getWritableDatabase();
                d.beginTransaction();
                SQLiteStatement ins = d.compileStatement("INSERT OR IGNORE INTO deleted_keys(did,mid,ts,data,attachment_saved) VALUES(?,?,?,?,?)");
                SQLiteStatement upd = d.compileStatement("UPDATE deleted_keys SET data=? WHERE did=? AND mid=? AND (data IS NULL OR data='' OR data='[deleted]')");
                for (int i = 0; i < arr.length(); i++) {
                    JSONArray row = arr.optJSONArray(i);
                    if (row == null || row.length() < 2) continue;
                    long did = row.optLong(0, 0L);
                    int mid = row.optInt(1, 0);
                    if (did == 0L || mid <= 0) continue;
                    long ts = row.length() > 2 ? row.optLong(2, 0L) : 0L;
                    String data = row.length() > 3 ? row.optString(3, "") : "";
                    int att = row.length() > 4 ? row.optInt(4, 0) : 0;
                    if (ts <= 0L) ts = System.currentTimeMillis() / 1000L;
                    ins.clearBindings();
                    ins.bindLong(1, did);
                    ins.bindLong(2, mid);
                    ins.bindLong(3, ts);
                    ins.bindString(4, data != null ? data : "");
                    ins.bindLong(5, att);
                    ins.executeInsert();
                    if (data != null && !data.isEmpty() && !"[deleted]".equals(data)) {
                        upd.clearBindings();
                        upd.bindString(1, data);
                        upd.bindLong(2, did);
                        upd.bindLong(3, mid);
                        upd.executeUpdateDelete();
                    }
                    long k = pk(did, mid);
                    this.rem.add(Long.valueOf(k));
                    this.remTsCache.put(Long.valueOf(k), Long.valueOf(ts));
                    Set<Integer> s = Main.deletedStore.get(Long.valueOf(did));
                    if (s == null) {
                        s = ConcurrentHashMap.newKeySet();
                        Set<Integer> prev = Main.deletedStore.putIfAbsent(Long.valueOf(did), s);
                        if (prev != null) s = prev;
                    }
                    s.add(Integer.valueOf(mid));
                    count++;
                }
                d.setTransactionSuccessful();
            } catch (Throwable t) {
                Main.err("importDel", new Exception(t));
            } finally {
                if (d != null) {
                    try { d.endTransaction(); } catch (Throwable ignored) {}
                }
            }
            return count;
        }

        public void clearAllDeleted() {
            try {
                this.helper.getWritableDatabase().delete("deleted_keys", null, null);
                this.rem.clear();
                this.remTsCache.clear();
                Main.deletedStore.clear();
            } catch (Throwable t) {
                Main.err("clearAllDeleted", new Exception(t));
            }
        }

        // Check if message ID exists in vault for ANY dialog (used when dialog_id unavailable)

        public boolean isRemAny(int i) {

            for (Long key : this.rem) {

                if ((key.intValue() & 0xFFFFFFFF) == i) {

                    return true;

                }

            }

            return false;

        }

        public long remTs(long j, int i) {

            try {

                long k = pk(j, i);

                Long cached = remTsCache.get(Long.valueOf(k));

                if (cached != null) return cached.longValue();

                Cursor rawQuery = this.helper.getReadableDatabase().rawQuery("SELECT ts FROM deleted_keys WHERE did=? AND mid=? LIMIT 1", new String[]{String.valueOf(j), String.valueOf(i)});

                long j2 = rawQuery.moveToFirst() ? rawQuery.getLong(0) : 0L;

                rawQuery.close();

                if (j2 > 0) remTsCache.put(Long.valueOf(k), Long.valueOf(j2));

                return j2;

            } catch (Exception e) {

                return 0L;

            }

        }

        public void markRem(long j, Collection<Integer> collection, Map<Integer, String> map) {

            if (j == 489000L) return;

            markRemAsync(j, collection, map, null);

        }

        public void markRemAsync(long did, Collection<Integer> mids, Map<Integer, String> dataMap, Runnable onDone) {

            if (mids == null || mids.isEmpty() || did == 0 || did == 489000L) { if (onDone != null) onDone.run(); return; }

            final long fDid = did;

            final ArrayList<Integer> fMids = new ArrayList<>(mids);

            final Map<Integer, String> fDataMap = dataMap != null ? new HashMap<>(dataMap) : null;

            postToDbThread(() -> {

                try {

                    SQLiteDatabase d = helper.getWritableDatabase();

                    d.beginTransaction();

                    try {

                        SQLiteStatement s = d.compileStatement("INSERT OR IGNORE INTO deleted_keys(did,mid,ts,data,attachment_saved) VALUES(?,?,?,?,0)");

                        long now = System.currentTimeMillis();

                        for (int m : fMids) {

                            if (m <= 0) continue;

                            s.clearBindings();

                            s.bindLong(1, fDid);

                            s.bindLong(2, m);

                            s.bindLong(3, now);

                            String data = fDataMap != null ? fDataMap.get(m) : null;

                            if (data != null) s.bindString(4, data); else s.bindNull(4);

                            s.executeInsert();

                            long k = pk(fDid, m);

                            rem.add(Long.valueOf(k));

                            remTsCache.put(Long.valueOf(k), Long.valueOf(now));

                        }

                        s.close();

                        d.setTransactionSuccessful();

                    } finally { d.endTransaction(); }

                } catch (Exception e) {}

                if (onDone != null) AndroidUtilities.runOnUIThread(onDone);

            });

        }

        public int countRemovedForDialog(long j) {

            try {

                Cursor rawQuery = this.helper.getReadableDatabase().rawQuery("SELECT COUNT(*) FROM deleted_keys WHERE did=?", new String[]{String.valueOf(j)});

                int i = rawQuery.moveToFirst() ? rawQuery.getInt(0) : 0;

                rawQuery.close();

                return i;

            } catch (Exception e) {

                return 0;

            }

        }

        public List<DeletedItem> getRemovedListPage(long j, int i, int i2) {

            ArrayList arrayList = new ArrayList();

            try {

                Cursor rawQuery;

                if (j < 0) {

                    long alt = (j < -1000000000000L) ? -(-j - 1000000000000L) : (-1000000000000L - (-j));

                    rawQuery = this.helper.getReadableDatabase().rawQuery("SELECT mid, data, ts, attachment_saved FROM deleted_keys WHERE did IN (?, ?) ORDER BY ts DESC LIMIT ? OFFSET ?", new String[]{String.valueOf(j), String.valueOf(alt), String.valueOf(i2), String.valueOf(i)});

                } else {

                    rawQuery = this.helper.getReadableDatabase().rawQuery("SELECT mid, data, ts, attachment_saved FROM deleted_keys WHERE did=? ORDER BY ts DESC LIMIT ? OFFSET ?", new String[]{String.valueOf(j), String.valueOf(i2), String.valueOf(i)});

                }

                while (rawQuery.moveToNext()) {

                    arrayList.add(new DeletedItem(rawQuery.getInt(0), rawQuery.getString(1), rawQuery.getLong(2), rawQuery.getInt(3)));

                }

                rawQuery.close();

            } catch (Exception e) {

            }

            return arrayList;

        }

        public void purgeAllForDialog(long j) {

            purgeAllForDialogAsync(j, null);

        }

        public void purgeAllForDialogAsync(long did, Runnable onDone) {

            if (did == 0) { if (onDone != null) onDone.run(); return; }

            final long fDid = did;

            postToDbThread(() -> {

                try {

                    SQLiteDatabase d = helper.getWritableDatabase();

                    d.delete("deleted_keys", "did=?", new String[]{String.valueOf(fDid)});

                    ArrayList<Long> toRemove = new ArrayList<>();

                    for (Long k : rem) { if ((k >> 32) == fDid) toRemove.add(k); }

                    rem.removeAll(toRemove);

                    for (Long k : toRemove) { remTsCache.remove(k); }

                } catch (Exception e) {}

                if (onDone != null) AndroidUtilities.runOnUIThread(onDone);

            });

        }

        public ArrayList<Integer> allMessageIdsByDid(long did) {

            ArrayList<Integer> out = new ArrayList<>();

            try {

                Cursor c = helper.getReadableDatabase().rawQuery("SELECT mid FROM deleted_keys WHERE did=?", new String[]{String.valueOf(did)});

                while (c.moveToNext()) out.add(c.getInt(0));

                c.close();

            } catch (Exception e) {}

            return out;

        }

        public String getData(long did, int mid) {

            try {

                Cursor c = helper.getReadableDatabase().rawQuery("SELECT data FROM deleted_keys WHERE did=? AND mid=? LIMIT 1", new String[]{String.valueOf(did), String.valueOf(mid)});

                String data = null;

                if (c.moveToFirst()) data = c.getString(0);

                c.close();

                return data;

            } catch (Exception e) { return null; }

        }

        public ArrayList<Integer> getRemovedMids(long j) {

            ArrayList<Integer> arrayList = new ArrayList<>();

            try {

                Cursor rawQuery = this.helper.getReadableDatabase().rawQuery("SELECT mid FROM deleted_keys WHERE did=? ORDER BY ts DESC", new String[]{String.valueOf(j)});

                while (rawQuery.moveToNext()) {

                    arrayList.add(Integer.valueOf(rawQuery.getInt(0)));

                }

                rawQuery.close();

            } catch (Exception e) {

            }

            return arrayList;

        }

        

        public static class DeletedItem {

            public final int mid;

            public final String text;

            public final long ts;

            public final int attachmentSaved;

            public DeletedItem(int i, String str, long j) {

                this(i, str, j, 0);

            }

            public DeletedItem(int i, String str, long j, int attachmentSaved) {

                this.mid = i;

                this.text = str;

                this.ts = j;

                this.attachmentSaved = attachmentSaved;

            }

        }

        public void updateRemovedText(long j, Map<Integer, String> map) {

            updateRemovedTextAsync(j, map, null);

        }

        public void updateRemovedTextAsync(long did, Map<Integer, String> textMap, Runnable onDone) {

            if (textMap == null || textMap.isEmpty()) { if (onDone != null) onDone.run(); return; }

            final long fDid = did;

            final Map<Integer, String> fTextMap = new HashMap<>(textMap);

            postToDbThread(() -> {

                try {

                    SQLiteDatabase d = helper.getWritableDatabase();

                    SQLiteStatement s = d.compileStatement("UPDATE deleted_keys SET data=? WHERE did=? AND mid=? AND (data IS NULL OR data='' OR data='[deleted]')");

                    for (Map.Entry<Integer, String> e : fTextMap.entrySet()) {

                        if (e.getValue() == null || e.getValue().isEmpty()) continue;

                        s.clearBindings();

                        s.bindString(1, e.getValue());

                        s.bindLong(2, fDid);

                        s.bindLong(3, e.getKey());

                        s.executeUpdateDelete();

                    }

                    s.close();

                } catch (Exception e) {}

                if (onDone != null) AndroidUtilities.runOnUIThread(onDone);

            });

        }

        // Mark attachment as successfully saved for a specific message

        public void markAttachmentSaved(long did, int mid) {

            postToDbThread(() -> {

                try {

                    SQLiteDatabase d = helper.getWritableDatabase();

                    SQLiteStatement s = d.compileStatement("UPDATE deleted_keys SET attachment_saved=1 WHERE did=? AND mid=?");

                    s.bindLong(1, did);

                    s.bindLong(2, mid);

                    s.executeUpdateDelete();

                    s.close();

                } catch (Exception e) {}

            });

        }

        // Mark attachment as failed/missing for a specific message (download failed)

        public void markAttachmentMissing(long did, int mid) {

            postToDbThread(() -> {

                try {

                    SQLiteDatabase d = helper.getWritableDatabase();

                    SQLiteStatement s = d.compileStatement("UPDATE deleted_keys SET attachment_saved=-1 WHERE did=? AND mid=?");

                    s.bindLong(1, did);

                    s.bindLong(2, mid);

                    s.executeUpdateDelete();

                    s.close();

                } catch (Exception e) {}

            });

        }

        // Check if attachment was saved for a message

        public int getAttachmentSavedStatus(long did, int mid) {

            try {

                Cursor c = helper.getReadableDatabase().rawQuery("SELECT attachment_saved FROM deleted_keys WHERE did=? AND mid=? LIMIT 1", new String[]{String.valueOf(did), String.valueOf(mid)});

                int status = 0;

                if (c.moveToFirst()) {

                    status = c.getInt(0);

                }

                c.close();

                return status; // 0 = not saved/pending, 1 = saved, -1 = failed

            } catch (Exception e) {

                return 0;

            }

        }

        public void purge(long j, ArrayList<Integer> arrayList) {

            purgeAsync(j, arrayList, null);

        }

        public void purgeAsync(long did, ArrayList<Integer> mids, Runnable onDone) {

            if (mids == null || mids.isEmpty()) { if (onDone != null) onDone.run(); return; }

            final long fDid = did;

            final ArrayList<Integer> fMids = new ArrayList<>(mids);

            postToDbThread(() -> {

                try {

                    SQLiteDatabase d = helper.getWritableDatabase();

                    d.beginTransaction();

                    try {

                        for (int m : fMids) { long k = pk(fDid, m); d.delete("deleted_keys", "did=? AND mid=?", new String[]{String.valueOf(fDid), String.valueOf(m)}); rem.remove(Long.valueOf(k)); remTsCache.remove(Long.valueOf(k)); }

                        d.setTransactionSuccessful();

                    } finally { d.endTransaction(); }

                } catch (Exception e) {}

                if (onDone != null) AndroidUtilities.runOnUIThread(onDone);

            });

        }

        public boolean isReadWhitelisted(long j) {

            return this.readWhitelist.contains(Long.valueOf(j));

        }

        public ArrayList<Long> getReadWhitelist() {

            return new ArrayList<>(this.readWhitelist);

        }

        public boolean addReadWhitelist(long j) {

            if (j <= 0) {

                return false;

            }

            this.readWhitelist.add(Long.valueOf(j));

            try {

                SQLiteStatement compileStatement = this.helper.getWritableDatabase().compileStatement("INSERT OR REPLACE INTO exception_users(did,exception_reading,exception_typing) VALUES(?,?,0)");

                compileStatement.bindLong(1, j);

                compileStatement.bindLong(2, 1L);

                compileStatement.executeInsert();

                compileStatement.close();

            } catch (Exception e) {

            }

            return true;

        }

        public boolean removeReadWhitelist(long j) {

            if (j <= 0) {

                return false;

            }

            this.readWhitelist.remove(Long.valueOf(j));

            try {

                this.helper.getWritableDatabase().delete("exception_users", "did=?", new String[]{String.valueOf(j)});

            } catch (Exception e) {

            }

            return true;

        }

        public ArrayList<String> getRegex() {

            return new ArrayList<>(this.regex);

        }

                public void saveShadowban(final long uid, final boolean hideDialog, final boolean hideInGroups) {
            postToDbThread(new Runnable() {
                @Override
                public void run() {
                    try {
                        SQLiteStatement s = helper.getWritableDatabase().compileStatement("INSERT OR REPLACE INTO shadowban(uid, hide_dialog, hide_groups) VALUES(?,?,?)");
                        s.bindLong(1, uid);
                        s.bindLong(2, hideDialog ? 1L : 0L);
                        s.bindLong(3, hideInGroups ? 1L : 0L);
                        s.executeInsert();
                        s.close();
                    } catch (Exception e) {}
                }
            });
        }

        public void removeShadowban(final long uid) {
            postToDbThread(new Runnable() {
                @Override
                public void run() {
                    try {
                        helper.getWritableDatabase().delete("shadowban", "uid=?", new String[]{String.valueOf(uid)});
                    } catch (Exception e) {}
                }
            });
        }

        public void saveExclusion(final long did, final int reading, final int typing) {
            postToDbThread(new Runnable() {
                @Override
                public void run() {
                    try {
                        SQLiteStatement s = helper.getWritableDatabase().compileStatement("INSERT OR REPLACE INTO dialog_exclusions(did, reading, typing) VALUES(?,?,?)");
                        s.bindLong(1, did);
                        s.bindLong(2, (long) reading);
                        s.bindLong(3, (long) typing);
                        s.executeInsert();
                        s.close();
                    } catch (Exception e) {}
                }
            });
        }

        public void removeExclusion(final long did) {
            postToDbThread(new Runnable() {
                @Override
                public void run() {
                    try {
                        helper.getWritableDatabase().delete("dialog_exclusions", "did=?", new String[]{String.valueOf(did)});
                    } catch (Exception e) {}
                }
            });
        }
public boolean addRegex(String str) {

            if (str == null || str.trim().isEmpty()) {

                return false;

            }

            String trim = str.trim();

            if (this.regex.contains(trim)) {

                return false;

            }

            this.regex.add(trim);

            try {

                SQLiteStatement compileStatement = this.helper.getWritableDatabase().compileStatement("INSERT OR IGNORE INTO regex_filters(regex) VALUES(?)");

                compileStatement.bindString(1, trim);

                compileStatement.executeInsert();

                compileStatement.close();

            } catch (Exception e) {

            }

            return true;

        }

        public boolean removeRegex(String str) {

            if (str == null) {

                return false;

            }

            String trim = str.trim();

            if (trim.isEmpty()) {

                return false;

            }

            this.regex.remove(trim);

            try {

                this.helper.getWritableDatabase().delete("regex_filters", "regex=?", new String[]{trim});

            } catch (Exception e) {

            }

            return true;

        }

        public boolean hasEdits(long j, int i) {

            return this.editedKeys.contains(j + ":" + i);

        }

        public ArrayList<EditedSummary> listEditedMessagesForDialog(long did) {
            ArrayList<EditedSummary> out = new ArrayList<>();
            if (did == 0L) return out;
            long altDid = did;
            if (did < -1000000000000L) {
                altDid = -(-did - 1000000000000L);
            } else if (did < 0) {
                altDid = -1000000000000L - (-did);
            }
            HashMap<String, Integer> counts = new HashMap<>();
            HashMap<String, Long> dates = new HashMap<>();
            HashMap<String, TLObject> lastMsgs = new HashMap<>();
            HashMap<String, String> prevTexts = new HashMap<>();
            HashMap<String, long[]> keys = new HashMap<>();
            Cursor c = null;
            try {
                SQLiteDatabase db = this.helper.getReadableDatabase();
                c = db.rawQuery(
                        "SELECT did, mid, ver, date, data FROM message_edits WHERE did=? OR did=? ORDER BY did, mid, ver ASC LIMIT 2000",
                        new String[]{String.valueOf(did), String.valueOf(altDid)}
                );
                if (c != null) {
                    while (c.moveToNext()) {
                        long rowDid = c.getLong(0);
                        int rowMid = c.getInt(1);
                        long d = c.getLong(3);
                        String k = rowDid + ":" + rowMid;
                        Integer prevCnt = counts.get(k);
                        counts.put(k, Integer.valueOf((prevCnt != null ? prevCnt.intValue() : 0) + 1));
                        Long prevDate = dates.get(k);
                        if (prevDate == null || d > prevDate.longValue()) {
                            dates.put(k, Long.valueOf(d));
                        }
                        TLObject prevMsg = lastMsgs.get(k);
                        String prevTextStr = prevMsg != null ? gs(prevMsg, "message") : null;
                        if (prevTextStr != null) {
                            prevTexts.put(k, prevTextStr);
                        }
                        TLObject m = deser(c.getBlob(4));
                        if (m != null) {
                            lastMsgs.put(k, m);
                        }
                        keys.put(k, new long[]{rowDid, rowMid});
                    }
                }
            } catch (Throwable t) {
                Main.err("listEdited", new Exception(t));
            } finally {
                if (c != null) {
                    try { c.close(); } catch (Throwable ignored) {}
                }
            }
            for (Map.Entry<String, long[]> e : keys.entrySet()) {
                String k = e.getKey();
                long[] pair = e.getValue();
                TLObject lm = lastMsgs.get(k);
                if (lm == null) continue;
                int cnt = counts.get(k) != null ? counts.get(k).intValue() : 1;
                long ld = dates.get(k) != null ? dates.get(k).longValue() : 0L;
                out.add(new EditedSummary(pair[0], (int) pair[1], cnt, ld, lm, prevTexts.get(k)));
            }
            out.sort((a, b) -> Long.compare(b.lastDate, a.lastDate));
            return out;
        }

        public ArrayList<TLObject> listVersionsOfEditedMessage(long did, int mid) {

            ArrayList<TLObject> out = new ArrayList<>();

            try {

                Cursor c = this.helper.getReadableDatabase().rawQuery("SELECT ver,date,data FROM message_edits WHERE did=? AND mid=? ORDER BY ver ASC", new String[]{String.valueOf(did), String.valueOf(mid)});

                while (c.moveToNext()) {

                    try {

                        TLObject m = deser(c.getBlob(2));

                        if (m != null) {

                            out.add(m);

                        }

                    } catch (Exception ignore) {}

                }

                c.close();

            } catch (Exception ignore) {}

            return out;

        }

        public List<EditItem> getEdits(long j, int i) {

            ArrayList arrayList = new ArrayList();

            try {

                Cursor rawQuery = this.helper.getReadableDatabase().rawQuery("SELECT ver,date,data FROM message_edits WHERE did=? AND mid=? ORDER BY ver ASC", new String[]{String.valueOf(j), String.valueOf(i)});

                while (rawQuery.moveToNext()) {

                    String str = "";

                    try {

                        TLObject deser = deser(rawQuery.getBlob(2));

                        String deserMsg = deser != null ? gs(deser, "message") : null;
                        if (deserMsg != null) {

                            str = deserMsg;

                        }

                    } catch (Exception e) {

                    }

                    arrayList.add(new EditItem(rawQuery.getInt(0), rawQuery.getLong(1), str));

                }

                rawQuery.close();

            } catch (Exception e2) {

            }

            return arrayList;

        }

        public void saveOrig(long j, int i, Object message) {

            saveOrigAsync(j, i, message, null);

        }

        public void saveOrigAsync(long j, int i, Object message, Runnable onDone) {

            final long fJ = j;

            final int fI = i;

            final Object fMsg = message;

            postToDbThread(() -> {

                try {

                    SQLiteStatement compileStatement = this.helper.getWritableDatabase().compileStatement("INSERT OR IGNORE INTO message_edits(did,mid,ver,date,data) VALUES(?,?,0,?,?)");

                    compileStatement.bindLong(1, fJ);

                    compileStatement.bindLong(2, fI);

                    compileStatement.bindLong(3, System.currentTimeMillis());

                    byte[] s = ser(fMsg);

                    if (s == null) {

                        s = new byte[0];

                    }

                    compileStatement.bindBlob(4, s);

                    compileStatement.executeInsert();

                    compileStatement.close();

                } catch (Exception e) {

                }

                if (onDone != null) AndroidUtilities.runOnUIThread(onDone);

            });

        }

        public void saveVer(long j, int i, Object message) {

            saveVerAsync(j, i, message, null);

        }

        public void saveVerAsync(long j, int i, Object message, Runnable onDone) {

            final long fJ = j;

            final int fI = i;

            final Object fMsg = message;

            postToDbThread(() -> {

                try {

                    SQLiteDatabase writableDatabase = this.helper.getWritableDatabase();

                    writableDatabase.beginTransaction();

                    try {

                        int max = 1;
                        Cursor rawQuery = writableDatabase.rawQuery("SELECT MAX(ver) FROM message_edits WHERE did=? AND mid=?", new String[]{String.valueOf(fJ), String.valueOf(fI)});
                        try {
                            max = (!rawQuery.moveToFirst() || rawQuery.isNull(0)) ? 1 : Math.max(1, rawQuery.getInt(0) + 1);
                        } finally {
                            rawQuery.close();
                        }

                        SQLiteStatement compileStatement = writableDatabase.compileStatement("INSERT INTO message_edits(did,mid,ver,date,data) VALUES(?,?,?,?,?)");

                        compileStatement.bindLong(1, fJ);

                        compileStatement.bindLong(2, fI);

                        compileStatement.bindLong(3, max);

                        compileStatement.bindLong(4, System.currentTimeMillis());

                        byte[] s = ser(fMsg);

                        if (s == null) {

                            s = new byte[0];

                        }

                        compileStatement.bindBlob(5, s);

                        compileStatement.executeInsert();

                        compileStatement.close();

                        writableDatabase.setTransactionSuccessful();

                        this.editedKeys.add(fJ + ":" + fI);

                    } finally {

                        writableDatabase.endTransaction();

                    }

                } catch (Exception e) {

                }

                if (onDone != null) AndroidUtilities.runOnUIThread(onDone);

            });

        }

        public void wipe() {

            wipeAsync(null);

        }

        public void wipeAsync(Runnable onDone) {

            postToDbThread(() -> {

                try {

                    SQLiteDatabase writableDatabase = this.helper.getWritableDatabase();

                    writableDatabase.beginTransaction();

                    try {

                        writableDatabase.delete("deleted_keys", null, null);

                        writableDatabase.delete("message_edits", null, null);

                        writableDatabase.setTransactionSuccessful();

                        this.rem.clear();

                        this.remTsCache.clear();

                        this.editedKeys.clear();

                    } finally {

                        writableDatabase.endTransaction();

                    }

                } catch (Exception e) {

                }

                if (onDone != null) AndroidUtilities.runOnUIThread(onDone);

            });

        }

        private static byte[] ser(Object message) {
            if (!(message instanceof TLObject)) {
                return null;
            }
            TLObject tl = (TLObject) message;
            SerializedData serializedData = new SerializedData(tl.getObjectSize());
            tl.serializeToStream(serializedData);
            byte[] byteArray = serializedData.toByteArray();
            serializedData.cleanup();
            return byteArray;
        }

        static TLObject deser(byte[] bArr) {
            if (bArr == null || bArr.length == 0) {
                return null;
            }
            SerializedData serializedData = new SerializedData(bArr);
            Object obj = deserializeMsgCompat(serializedData, serializedData.readInt32(false));
            serializedData.cleanup();
            return obj instanceof TLObject ? (TLObject) obj : null;
        }

        

        public static class EditItem {

            public final String text;

            public final long ts;

            public final int ver;

            public EditItem(int i, long j, String str) {

                this.ver = i;

                this.ts = j;

                this.text = str;

            }

        }

        

        

        public static class DbHelper extends SQLiteOpenHelper {

            DbHelper(Context context, String str) {

                super(context, str, (SQLiteDatabase.CursorFactory) null, 9);

            }

            @Override

            public void onConfigure(SQLiteDatabase db) {

                db.enableWriteAheadLogging();

                db.execSQL("PRAGMA synchronous=NORMAL");

                db.execSQL("PRAGMA foreign_keys=ON");

            }

            @Override // android.database.sqlite.SQLiteOpenHelper

            public void onCreate(SQLiteDatabase sQLiteDatabase) {

                sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS deleted_keys(did INTEGER NOT NULL,mid INTEGER NOT NULL,ts INTEGER NOT NULL,data TEXT,attachment_saved INTEGER NOT NULL DEFAULT 0,PRIMARY KEY(did,mid))");

                sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS idx_del_ts ON deleted_keys(did,ts)");

                sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS idx_del_did ON deleted_keys(did,mid)");

                sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS message_edits(did INTEGER NOT NULL,mid INTEGER NOT NULL,ver INTEGER NOT NULL,date INTEGER NOT NULL,data BLOB NOT NULL,PRIMARY KEY(did,mid,ver))");

                sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS idx_edits_did_mid ON message_edits(did,mid)");

                sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS exception_users(did INTEGER NOT NULL,exception_reading INTEGER NOT NULL DEFAULT 0,exception_typing INTEGER NOT NULL DEFAULT 0,PRIMARY KEY(did))");

                sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS regex_filters(regex TEXT NOT NULL,PRIMARY KEY(regex))");

                sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS channel_titles(id INTEGER PRIMARY KEY AUTOINCREMENT, chat_id INTEGER NOT NULL, old_title TEXT NOT NULL DEFAULT '', new_title TEXT NOT NULL, ts INTEGER NOT NULL, account INTEGER NOT NULL DEFAULT -1)");

                sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS idx_channel_titles_chat ON channel_titles(chat_id, ts)");

            }

            @Override // android.database.sqlite.SQLiteOpenHelper

            public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {

                onCreate(sQLiteDatabase);

            }

        }

    }

    public static class ColorCircle extends View {

        public int color;

        public boolean isCustom;

        public boolean isDefault;

        private boolean isSelected;

        private Paint fillPaint = new Paint(Paint.ANTI_ALIAS_FLAG);

        private Paint strokePaint = new Paint(Paint.ANTI_ALIAS_FLAG);

        private int defaultCircleColor;
        private int selectedRingColor;

        public ColorCircle(Context context, int color, boolean isCustom) {

            super(context);

            this.color = color;

            this.isCustom = isCustom;

            setWillNotDraw(false);

            M3Palette pal = M3Palette.resolve(context);
            this.defaultCircleColor = pal.outline;
            this.selectedRingColor = pal.primary;

            strokePaint.setStyle(Paint.Style.STROKE);

            strokePaint.setStrokeWidth(AndroidUtilities.dp(2.5f));

            int rippleColor = (pal.onSurface & 0x00FFFFFF) | 0x22000000;
            setBackground(createM3Ripple(0, rippleColor, 999, 999, 0));

        }

        public void setSelectedColor(boolean s) { this.isSelected = s; invalidate(); }

        @Override

        protected void onDraw(Canvas canvas) {

            int cx = getWidth() / 2;

            int cy = getHeight() / 2;

            int r = AndroidUtilities.dp(15);

            if (isCustom) {

                android.graphics.SweepGradient shader = new android.graphics.SweepGradient(cx, cy,

                    new int[]{0xFFE53935, 0xFFFFB300, 0xFF43A047, 0xFF1E88E5, 0xFF8E24AA, 0xFFE53935}, null);

                fillPaint.setShader(shader);

                canvas.drawCircle(cx, cy, r, fillPaint);

                fillPaint.setShader(null);

                if (color != 0) {

                    fillPaint.setColor(color);

                    canvas.drawCircle(cx, cy, r - AndroidUtilities.dp(3), fillPaint);

                }

            } else if (isDefault) {

                fillPaint.setColor(defaultCircleColor);

                canvas.drawCircle(cx, cy, r, fillPaint);

            } else {

                fillPaint.setColor(color);

                canvas.drawCircle(cx, cy, r, fillPaint);

            }

            if (isSelected) {

                strokePaint.setColor(selectedRingColor);

                canvas.drawCircle(cx, cy, r + AndroidUtilities.dp(3.5f), strokePaint);

            }

        }

    }

    public static class DeletedCustomizeFragment extends BaseFragment {

        // Кастомизация вида удалённых сообщений (перенесено из re:extera

        // CustomizationFragment): живое превью, свой префикс + эмодзи-метка,

        // выбор цвета (стандартные + произвольный), прозрачность со слайдером.

        private ChatMessageCell previewCell;

        private LinearLayout colorsLayout;

        private View customCircleView;

        private Runnable pendingPreview;

        private android.widget.Switch opacitySwitch;

        private SeekBar alphaSlider;

        private TextView alphaValue;

        @Override

        public View createView(Context context) {

            hasOwnBackground = true;

            Theme.createChatResources(context, false);

            final M3Palette pal = M3Palette.resolve(context);

            actionBar.setAddToContainer(false);

            actionBar.setOccupyStatusBar(!AndroidUtilities.isTablet());

            actionBar.setBackButtonDrawable(new BackDrawable(false));

            actionBar.setAllowOverlayTitle(false);

            styleActionBarM3(actionBar, pal);

            actionBar.setActionBarMenuOnItemClick(new ActionBar.ActionBarMenuOnItemClick() {

                @Override public void onItemClick(int id) { if (id == -1) finishFragment(); }

            });

            actionBar.setTitle(tr("\u0423\u0434\u0430\u043b\u0451\u043d\u043a\u0438", "Deleted messages"));

            SizeNotifierFrameLayout content = new SizeNotifierFrameLayout(context);

            content.setOccupyStatusBar(!AndroidUtilities.isTablet());

            content.setBackgroundImage(Theme.getCachedWallpaper(), Theme.isWallpaperMotion());

            int topInset = ActionBar.getCurrentActionBarHeight() + (actionBar.getOccupyStatusBar() ? AndroidUtilities.statusBarHeight : 0);
            int bottomInset = AndroidUtilities.dp(24) + getNavBarInset(context);

            ScrollView sv = new ScrollView(context);

            sv.setFillViewport(true);

            sv.setClipToPadding(false);

            sv.setPadding(0, topInset, 0, bottomInset);

            LinearLayout root = new LinearLayout(context);

            root.setOrientation(LinearLayout.VERTICAL);

            int side = AndroidUtilities.dp(16);

            FrameLayout previewCard = new FrameLayout(context);

            previewCard.addView(buildPreview(context), LayoutHelper.createFrame(-1, -2));

            root.addView(previewCard, LayoutHelper.createFrame(-1, -2, 0, 0, AndroidUtilities.dp(8), 0, AndroidUtilities.dp(4)));

            FrameLayout markCard = card(context, pal);

            markCard.addView(buildMarkSection(context, pal), LayoutHelper.createFrame(-1, -2));

            root.addView(markCard, LayoutHelper.createFrame(-1, -2, 0, side, AndroidUtilities.dp(8), side, 0));

            FrameLayout colorCard = card(context, pal);

            colorCard.addView(buildColorSection(context, pal), LayoutHelper.createFrame(-1, -2));

            root.addView(colorCard, LayoutHelper.createFrame(-1, -2, 0, side, AndroidUtilities.dp(12), side, 0));

            FrameLayout opCard = card(context, pal);

            opCard.addView(buildOpacitySection(context, pal), LayoutHelper.createFrame(-1, -2));

            root.addView(opCard, LayoutHelper.createFrame(-1, -2, 0, side, AndroidUtilities.dp(12), side, 0));

            FrameLayout clearCard = new FrameLayout(context);
            clearCard.setElevation(0f);
            clearCard.addView(buildClearSection(context, pal), LayoutHelper.createFrame(-1, -2));

            root.addView(clearCard, LayoutHelper.createFrame(-1, -2, 0, side, AndroidUtilities.dp(12), side, AndroidUtilities.dp(16)));

            applyAlphaToPreview();

            sv.addView(root, LayoutHelper.createFrame(-1, -2));

            content.addView(sv, LayoutHelper.createFrame(-1, -1));

            content.addView(actionBar);

            fragmentView = content;

            return content;

        }

        private FrameLayout card(Context ctx, M3Palette pal) {

            FrameLayout c = new FrameLayout(ctx);

            c.setBackground(createM3Shape(pal.surfaceContainer, 24, 24, 0));
            c.setElevation(0f);

            return c;

        }

        private FrameLayout buildPreview(Context ctx) {

            FrameLayout wrap = new FrameLayout(ctx);

            ChatMessageCell cell = new ChatMessageCell(ctx, UserConfig.selectedAccount);

            try {

                Object replyMsg = newInst(CLS_TL_MESSAGE);

                sf(replyMsg, "message", tr("\u041f\u0440\u0438\u0432\u0435\u0442, \u043a\u0430\u043a \u0434\u0435\u043b\u0430?", "Hi, how are you?"));

                sf(replyMsg, "out", Boolean.TRUE); sf(replyMsg, "id", Integer.valueOf(2));

                Object rf = newInst(CLS_PEER_USER);

                sf(rf, "user_id", Long.valueOf(UserConfig.getInstance(UserConfig.selectedAccount).getClientUserId()));

                sf(replyMsg, "from_id", rf);

                MessageObject replyMO = newMessageObjectCompat(UserConfig.selectedAccount, replyMsg, true, false);

                Object msg = newInst(CLS_TL_MESSAGE);

                sf(msg, "message", tr("\u042d\u0442\u043e \u0441\u043e\u043e\u0431\u0449\u0435\u043d\u0438\u0435 \u0431\u044b\u043b\u043e \u0443\u0434\u0430\u043b\u0435\u043d\u043e", "This message was deleted"));

                sf(msg, "date", Integer.valueOf((int) (System.currentTimeMillis() / 1000)));

                sf(msg, "dialog_id", Long.valueOf(-999999999L)); sf(msg, "flags", Integer.valueOf(259 | 8));

                Object fr = newInst(CLS_PEER_USER);

                sf(fr, "user_id", Long.valueOf(UserConfig.getInstance(UserConfig.selectedAccount).getClientUserId())); sf(msg, "from_id", fr); sf(msg, "id", Integer.valueOf(1));

                sf(msg, "media", newInst(CLS_MESSAGE_MEDIA_EMPTY)); sf(msg, "out", Boolean.TRUE);

                Object rh = newInst(CLS_MESSAGE_REPLY_HEADER);

                sf(rh, "reply_to_msg_id", Integer.valueOf(2)); sf(msg, "reply_to", rh);

                Object pr = newInst(CLS_PEER_USER);

                sf(pr, "user_id", Long.valueOf(-999999999L)); sf(msg, "peer_id", pr);

                MessageObject mo = newMessageObjectCompat(UserConfig.selectedAccount, msg, true, false);

                mo.deleted = true; mo.eventId = 1;

                mo.customName = tr("\u041f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u0442\u0435\u043b\u044c", "User");

                mo.customReplyName = tr("\u0414\u0440\u0443\u0433", "Friend");

                mo.replyMessageObject = replyMO; mo.resetLayout();

                cell.isChat = true; cell.setFullyDraw(true);

                if (Main.hm != null) Main.hm.ensureDeletedCellHooks();

                cell.setMessageObject(mo, null, false, false, false);

            } catch (Exception e) {}

            // Раньше здесь ставился отдельный Drawable через getCachedWallpaperNonBlocking() —

            // он ощутимо ниже качеством и сжат по высоте относительно фона всего экрана

            // (getCachedWallpaper()), из-за чего был виден шов между превью и остальным

            // экраном. Теперь wrap остаётся прозрачным (фон не выставляется вовсе), и сквозь

            // него, и сквозь прозрачную previewCard в createView(), виден один и тот же

            // полноценный фон content — переход исчезает полностью.

            wrap.addView(cell, LayoutHelper.createFrame(-1, -2, Gravity.TOP | Gravity.CENTER_HORIZONTAL, 8, 8, 8, 8));

            previewCell = cell;

            return wrap;

        }

        // Секция tr("метка","label"): своё текстовое слово + кнопка выбора эмодзи (короткое

        // нажатие — выбор, долгое — сброс). Если и то и другое пусто — значок корзины.

        private View buildMarkSection(Context ctx, M3Palette pal) {

            LinearLayout sec = new LinearLayout(ctx);

            sec.setOrientation(LinearLayout.VERTICAL);

            int pad = AndroidUtilities.dp(16);

            sec.setPadding(pad, pad, pad, pad);

            TextView hdr = new TextView(ctx);

            hdr.setText(tr("\u041c\u0435\u0442\u043a\u0430 \u0443\u0434\u0430\u043b\u0451\u043d\u043d\u043e\u0433\u043e", "Deleted mark"));

            hdr.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 14);

            hdr.setTypeface(AndroidUtilities.getTypeface("fonts/rmedium.ttf"));

            hdr.setTextColor(pal.primary);

            sec.addView(hdr);

            LinearLayout row = new LinearLayout(ctx);

            row.setOrientation(LinearLayout.HORIZONTAL);

            row.setGravity(Gravity.CENTER_VERTICAL);

            row.setPadding(0, AndroidUtilities.dp(10), 0, 0);

            EditTextBoldCursor inp = new EditTextBoldCursor(ctx);

            inp.setText(HookManager.deletedMarkText());

            inp.setHint(tr("\u041f\u0443\u0441\u0442\u043e \u2014 \u0437\u043d\u0430\u0447\u043e\u043a \u043a\u043e\u0440\u0437\u0438\u043d\u044b", "Empty \u2014 trash icon"));

            inp.setSingleLine(true);

            inp.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 15);

            inp.setTextColor(pal.onSurface);

            inp.setHintTextColor(pal.onSurfaceVariant);

            inp.setBackground(createM3Shape(pal.surfaceContainerHigh, 12, 12, pal.outlineVariant));
            inp.setPadding(AndroidUtilities.dp(14), AndroidUtilities.dp(11), AndroidUtilities.dp(14), AndroidUtilities.dp(11));
            try { inp.setCursorColor(pal.primary); } catch (Throwable ignored) {}

            row.addView(inp, new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1.0f));

            inp.addTextChangedListener(new TextWatcher() {

                @Override

                public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

                @Override

                public void onTextChanged(CharSequence s, int start, int before, int count) {

                    try {

                        Main.cfg.prefs().edit().putString("del_custom_label", s != null ? s.toString() : "").apply();

                        refreshPreview();

                    } catch (Exception e) {

                    }

                }

                @Override

                public void afterTextChanged(Editable s) {}

            });

            TextView clearBtn = new TextView(ctx);

            clearBtn.setText(tr("\u0421\u0431\u0440\u043e\u0441\u0438\u0442\u044c", "Reset"));
            clearBtn.setAllCaps(false);

            clearBtn.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 14);
            clearBtn.setTypeface(AndroidUtilities.getTypeface("fonts/rmedium.ttf"));

            clearBtn.setPadding(AndroidUtilities.dp(16), AndroidUtilities.dp(10), AndroidUtilities.dp(16), AndroidUtilities.dp(10));

            clearBtn.setTextColor(pal.onSecondaryContainer);
            int btnRipple = (pal.onSecondaryContainer & 0x00FFFFFF) | 0x26000000;
            clearBtn.setBackground(createM3Ripple(pal.secondaryContainer, btnRipple, 999, 999, 0));

            clearBtn.setOnClickListener(v -> {
                try { v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP); } catch (Throwable ignored) {}

                inp.setText("");

                Main.cfg.prefs().edit().putLong("del_mark_emoji_id", 0L).apply();

                refreshPreview();

            });

            row.addView(clearBtn, LayoutHelper.createLinear(-2, -2, Gravity.CENTER_VERTICAL, 10, 0, 0, 0));

            sec.addView(row);

            return sec;

        }

        private View buildColorSection(Context ctx, M3Palette pal) {

            LinearLayout sec = new LinearLayout(ctx);

            sec.setOrientation(LinearLayout.VERTICAL);

            int pad = AndroidUtilities.dp(16);

            sec.setPadding(pad, pad, pad, pad);

            TextView hdr = new TextView(ctx);

            hdr.setText(tr("\u0426\u0432\u0435\u0442 \u043c\u0435\u0442\u043a\u0438", "Mark color"));

            hdr.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 14);

            hdr.setTypeface(AndroidUtilities.getTypeface("fonts/rmedium.ttf"));

            hdr.setTextColor(pal.primary);

            sec.addView(hdr);

            colorsLayout = new LinearLayout(ctx);

            colorsLayout.setOrientation(LinearLayout.HORIZONTAL);

            colorsLayout.setGravity(Gravity.CENTER_VERTICAL);

            colorsLayout.setPadding(0, AndroidUtilities.dp(10), 0, 0);

            int[] palette = {0, 0xFFE53935, 0xFF1E88E5, 0xFFFFB300, 0xFF43A047, 0xFF8E24AA};

            for (int c : palette) {

                final boolean isDefault = c == 0;

                ColorCircle circle = new ColorCircle(ctx, c, false);

                circle.isDefault = isDefault;

                colorsLayout.addView(circle, LayoutHelper.createLinear(42, 42, 0, 0, 8, 0));

                circle.setOnClickListener(v -> {
                    try { v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP); } catch (Throwable ignored) {}

                    Main.cfg.set("del_mark_color", isDefault ? 0 : c);

                    refreshColors();

                    refreshPreview();

                });

            }

            ColorCircle custom = new ColorCircle(ctx, 0, true);

            customCircleView = custom;

            colorsLayout.addView(custom, LayoutHelper.createLinear(42, 42, 0, 0, 8, 0));

            custom.setOnClickListener(v -> {
                try { v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP); } catch (Throwable ignored) {}

                int current = Main.cfg.i("del_mark_custom_color", 0);

                if (current != 0 && Main.cfg.i("del_mark_color", 0) == current) {

                    showColorPickerDialog(current);

                } else if (current != 0) {

                    Main.cfg.set("del_mark_color", current);

                    refreshColors();

                    refreshPreview();

                } else {

                    showColorPickerDialog(Main.cfg.i("del_mark_color", 0));

                }

            });

            HorizontalScrollView hsv = new HorizontalScrollView(ctx);

            hsv.setHorizontalScrollBarEnabled(false);

            hsv.addView(colorsLayout);

            sec.addView(hsv);

            refreshColors();

            return sec;

        }

        private void showColorPickerDialog(int initialColor) {

            try {

                Context c = getParentActivity(); if (c == null) return;

                final int[] selectedColor = {initialColor == 0 ? 0xFFF5365A : initialColor};

                org.telegram.ui.ActionBar.AlertDialog.Builder b = new org.telegram.ui.ActionBar.AlertDialog.Builder(c);

                b.setTitle(tr("\u0426\u0432\u0435\u0442", "Color"));

                LinearLayout container = new LinearLayout(c);

                container.setOrientation(LinearLayout.VERTICAL);

                container.setPadding(AndroidUtilities.dp(16), AndroidUtilities.dp(8), AndroidUtilities.dp(16), AndroidUtilities.dp(8));

                ColorPicker colorPicker = new ColorPicker(c, false, new ColorPicker.ColorPickerDelegate() {

                    @Override

                    public void setColor(int color, int state, boolean notify) {

                        selectedColor[0] = color;

                        Main.cfg.set("del_mark_color", color);

                        refreshPreview();

                    }

                });

                container.addView(colorPicker, LayoutHelper.createFrame(-1, 240));

                try {

                    selectedColor[0] = colorPicker.getColor();

                } catch (Exception ignored) {}

                b.setView(container);

                b.setPositiveButton(tr("OK", "OK"), (d, w) -> {

                    Main.cfg.set("del_mark_custom_color", selectedColor[0]);

                    Main.cfg.set("del_mark_color", selectedColor[0]);

                    refreshColors();

                    refreshPreview();

                });

                b.setNegativeButton(tr("\u041e\u0442\u043c\u0435\u043d\u0430", "Cancel"), (d, w) -> {

                    Main.cfg.set("del_mark_color", initialColor);

                    refreshColors();

                    refreshPreview();

                });

                org.telegram.ui.ActionBar.AlertDialog dlg = b.create();
                showDialog(dlg);
                styleAlertDialogButtonsM3(dlg, M3Palette.resolve(c), false);

            } catch (Exception e) {

            }

        }

        private void refreshColors() {

            if (colorsLayout == null) return;

            int sel = Main.cfg.i("del_mark_color", 0);

            int custom = Main.cfg.i("del_mark_custom_color", 0);

            for (int i = 0; i < colorsLayout.getChildCount(); i++) {

                View ch = colorsLayout.getChildAt(i);

                if (ch instanceof ColorCircle) {

                    ColorCircle cc = (ColorCircle) ch;

                    if (cc.isCustom) {

                        cc.color = custom;

                        cc.setSelectedColor(sel != 0 && sel == custom);

                    } else {

                        cc.setSelectedColor(sel == cc.color);

                    }

                    cc.invalidate();

                }

            }

        }

        // Прозрачность: переключатель + слайдер 10–100%.

        private View buildOpacitySection(Context ctx, M3Palette pal) {

            LinearLayout sec = new LinearLayout(ctx);

            sec.setOrientation(LinearLayout.VERTICAL);

            int pad = AndroidUtilities.dp(16);

            sec.setPadding(pad, pad, pad, pad);

            LinearLayout headerRow = new LinearLayout(ctx);

            headerRow.setOrientation(LinearLayout.HORIZONTAL);

            headerRow.setGravity(Gravity.CENTER_VERTICAL);

            TextView hdr = new TextView(ctx);

            hdr.setText(tr("\u041f\u0440\u043e\u0437\u0440\u0430\u0447\u043d\u043e\u0441\u0442\u044c", "Opacity"));

            hdr.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 14);

            hdr.setTypeface(AndroidUtilities.getTypeface("fonts/rmedium.ttf"));

            hdr.setTextColor(pal.primary);

            headerRow.addView(hdr, new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1.0f));

            alphaValue = new TextView(ctx);

            alphaValue.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 13);
            alphaValue.setTypeface(AndroidUtilities.getTypeface("fonts/rmedium.ttf"));
            alphaValue.setTextColor(pal.onPrimaryContainer);
            alphaValue.setBackground(createM3Shape(pal.primaryContainer, 999, 999, 0));
            alphaValue.setPadding(AndroidUtilities.dp(10), AndroidUtilities.dp(4), AndroidUtilities.dp(10), AndroidUtilities.dp(4));

            headerRow.addView(alphaValue);

            sec.addView(headerRow);

            opacitySwitch = new android.widget.Switch(ctx);

            opacitySwitch.setChecked(Main.cfg.b("del_show_opacity", true));
            try {
                if (Build.VERSION.SDK_INT >= 23) {
                    int[][] states = new int[][] { new int[] { android.R.attr.state_checked }, new int[] {} };
                    opacitySwitch.setThumbTintList(new ColorStateList(states, new int[] { pal.onPrimary, pal.outline }));
                    opacitySwitch.setTrackTintList(new ColorStateList(states, new int[] { pal.primary, pal.surfaceContainerHighest }));
                }
            } catch (Throwable ignored) {}

            LinearLayout switchRow = new LinearLayout(ctx);

            switchRow.setOrientation(LinearLayout.HORIZONTAL);

            switchRow.setGravity(Gravity.CENTER_VERTICAL);
            switchRow.setPadding(0, AndroidUtilities.dp(10), 0, AndroidUtilities.dp(6));

            TextView swLabel = new TextView(ctx);

            swLabel.setText(tr("\u041f\u043e\u043b\u0443\u043f\u0440\u043e\u0437\u0440\u0430\u0447\u043d\u044b\u0435 \u0443\u0434\u0430\u043b\u0451\u043d\u043a\u0438", "Semi-transparent deleted"));

            swLabel.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 15);

            swLabel.setTextColor(pal.onSurface);

            switchRow.addView(swLabel, new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1.0f));

            switchRow.addView(opacitySwitch);

            opacitySwitch.setOnCheckedChangeListener((btn, checked) -> {
                try { btn.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP); } catch (Throwable ignored) {}

                Main.cfg.set("del_show_opacity", checked);

                HookManager.invalidateDelOpCache();

                if (alphaSlider != null) alphaSlider.setEnabled(checked);

                applyAlphaToPreview();

            });

            sec.addView(switchRow);

            int level = Main.cfg.i("del_opacity_level", 60);

            if (level >= 0 && level <= 4) {

                level = (int) (new float[]{100f, 80f, 60f, 40f, 20f}[level]);

                Main.cfg.set("del_opacity_level", level);

            }

            alphaSlider = new SeekBar(ctx);

            alphaSlider.setMax(90);

            alphaSlider.setProgress(Math.max(0, Math.min(90, level - 10)));

            alphaSlider.setEnabled(Main.cfg.b("del_show_opacity", true));
            try {
                if (Build.VERSION.SDK_INT >= 21) {
                    alphaSlider.setProgressTintList(ColorStateList.valueOf(pal.primary));
                    alphaSlider.setThumbTintList(ColorStateList.valueOf(pal.primary));
                    alphaSlider.setProgressBackgroundTintList(ColorStateList.valueOf(pal.surfaceContainerHighest));
                }
            } catch (Throwable ignored) {}

            alphaSlider.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {

                @Override

                public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {

                    if (alphaValue != null) alphaValue.setText((progress + 10) + "%");

                    if (fromUser) {

                        Main.cfg.set("del_opacity_level", progress + 10);

                        HookManager.invalidateDelOpCache();

                        applyAlphaToPreview();

                    }

                }

                @Override

                public void onStartTrackingTouch(SeekBar seekBar) {}

                @Override

                public void onStopTrackingTouch(SeekBar seekBar) {}

            });

            alphaValue.setText(level + "%");

            LinearLayout sliderRow = new LinearLayout(ctx);

            sliderRow.setOrientation(LinearLayout.HORIZONTAL);

            sliderRow.setGravity(Gravity.CENTER_VERTICAL);
            sliderRow.setPadding(0, AndroidUtilities.dp(4), 0, 0);

            TextView lo = new TextView(ctx);

            lo.setText("10%");

            lo.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 12);

            lo.setTextColor(pal.onSurfaceVariant);

            TextView hi = new TextView(ctx);

            hi.setText("100%");

            hi.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 12);

            hi.setTextColor(pal.onSurfaceVariant);

            sliderRow.addView(lo);

            sliderRow.addView(alphaSlider, new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1.0f));

            sliderRow.addView(hi);

            sec.addView(sliderRow);

            return sec;

        }

        private LinearLayout buildClearSection(final Context ctx, final M3Palette pal) {
            LinearLayout sec = new LinearLayout(ctx);
            sec.setOrientation(LinearLayout.VERTICAL);
            int padH = AndroidUtilities.dp(18);
            int padV = AndroidUtilities.dp(16);
            sec.setPadding(padH, padV, padH, padV);
            int errRipple = (pal.onErrorContainer & 0x00FFFFFF) | 0x26000000;
            sec.setBackground(createM3Ripple(pal.errorContainer, errRipple, 24, 24, 0));
            sec.setElevation(0f);

            TextView title = new TextView(ctx);
            title.setText(tr("Очистить базу удалённых", "Clear deleted database"));
            title.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 15);
            title.setTypeface(AndroidUtilities.getTypeface("fonts/rmedium.ttf"));
            title.setTextColor(pal.onErrorContainer);
            sec.addView(title);

            TextView sub = new TextView(ctx);
            sub.setText(tr("Сбросить базу сохранённых удалённых сообщений и устранить ложные срабатывания", "Reset saved deleted messages database and fix false positives"));
            sub.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 13);
            sub.setTextColor((pal.onErrorContainer & 0x00FFFFFF) | 0xCC000000);
            sub.setPadding(0, AndroidUtilities.dp(4), 0, 0);
            sec.addView(sub);

            sec.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try { v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP); } catch (Throwable ignored) {}
                    org.telegram.ui.ActionBar.AlertDialog.Builder builder = new org.telegram.ui.ActionBar.AlertDialog.Builder(getParentActivity());
                    builder.setTitle(tr("Очистка базы", "Clear database"));
                    builder.setMessage(tr("Вы уверены, что хотите полностью очистить базу сохранённых удалённых сообщений? Все текущие метки будут сброшены.", "Are you sure you want to completely clear the saved deleted messages database? All current marks will be reset."));
                    builder.setPositiveButton(tr("Очистить", "Clear"), (d, w) -> {
                        Main.clearAllDeletedData(() -> {
                            refreshPreview();
                            BulletinFactory.of(DeletedCustomizeFragment.this).createSuccessBulletin(tr("База удалённых сообщений успешно очищена", "Deleted messages database cleared")).show();
                        });
                    });
                    builder.setNegativeButton(tr("Отмена", "Cancel"), null);
                    org.telegram.ui.ActionBar.AlertDialog dlg = builder.create();
                    showDialog(dlg);
                    styleAlertDialogButtonsM3(dlg, pal, true);
                }
            });

            return sec;
        }

        private void applyAlphaToPreview() {

            if (previewCell == null) return;

            HookManager.invalidateDelOpCache();

            if (Main.cfg.b("del_show_opacity", true)) {

                previewCell.setTransitionAlpha(HookManager.access$3600());

            } else {

                previewCell.setTransitionAlpha(1.0f);

            }

            previewCell.invalidate();

        }

        private void refreshPreview() {

            if (pendingPreview != null && H != null) H.removeCallbacks(pendingPreview);

            pendingPreview = () -> {

                if (previewCell != null && previewCell.getMessageObject() != null) {

                    try {

                        // Сбрасываем кэш прозрачности (обычно живёт 2 сек), чтобы предпросмотр

                        // отражал выбранное значение прозрачности мгновенно.

                        HookManager.invalidateDelOpCache();

                        MessageObject mo = previewCell.getMessageObject();

                        mo.forceUpdate = true;

                        // setMessageObject с forceUpdate=true пересоздаёт currentTimeString

                        // tr("с нуля","from scratch") из даты сообщения, а hkMeasureTime вставит в неё

                        // метку с текущими настройками (префикс/эмодзи/значок/цвет).

                        previewCell.setMessageObject(mo, null, false, false, false);

                        applyAlphaToPreview();

                        previewCell.invalidate();

                    } catch (Exception ignored) {}

                }

            };

            if (H != null) {

                H.post(pendingPreview);

            }

        }

        @Override

        public void onFragmentDestroy() {

            if (fragmentView != null) {

                try {

                    fragmentView.clearFocus();

                    AndroidUtilities.hideKeyboard(fragmentView);

                } catch (Exception e) {

                }

            }

            super.onFragmentDestroy();

        }

    }

    public static void showDeletedCustomize() {

        Runnable r = () -> {

            try {

                BaseFragment last = LaunchActivity.getLastFragment();

                if (last == null) {

                    android.widget.Toast.makeText(ApplicationLoader.applicationContext, "DelCust: lastFragment=null", android.widget.Toast.LENGTH_LONG).show();

                    return;

                }

                last.presentFragment(new DeletedCustomizeFragment());

            } catch (Exception e) {

                android.widget.Toast.makeText(ApplicationLoader.applicationContext, "DelCust err: " + e.getMessage(), android.widget.Toast.LENGTH_LONG).show();

                Log.e(TAG, "[showDelCust] " + e.getMessage(), e);

            }

        };

        if (H != null) {

            if (Looper.myLooper() == Looper.getMainLooper()) {

                r.run();

            } else {

                H.post(r);

            }

        } else {

            android.widget.Toast.makeText(ApplicationLoader.applicationContext, "DelCust: H is null", android.widget.Toast.LENGTH_LONG).show();

        }

    }

    public static void copyError(String text) {

        try {

            android.content.ClipboardManager cm = (android.content.ClipboardManager) ApplicationLoader.applicationContext.getSystemService("clipboard");

            cm.setPrimaryClip(android.content.ClipData.newPlainText("error", text));

        } catch (Exception e) {}

    }

    

    public static class HookManager {

        private static final int SETTINGS_ENTRY_ID = 889100;

        private static Field fTs;

        private static Field fTw;

        private static Field fW;

        private static Field fTp;
        private static Field fPmReadDateExpirePeriod;

        private XC_MethodHook.Unhook sendReqHook;

        private static final Set<String> READ = mSet("TL_messages_readHistory", "TL_messages_readEncryptedHistory", "TL_messages_readDiscussion", "TL_channels_readHistory", "TL_messages_readMessageContents", "TL_channels_readMessageContents", "TL_messages_markDialogUnread");

        private static final Set<String> TYPE = mSet("TL_messages_setTyping", "TL_messages_setEncryptedTyping");

        private static final Set<String> STORY = mSet("TL_stories_readStories", "TL_stories_incrementStoryViews");

        private static final Set<String> SEND = mSet("TL_messages_sendMessage", "TL_messages_sendMedia", "TL_messages_sendMultiMedia");

        private static boolean fInit = false;

        private static final Set<Integer> deletedCellIds = ConcurrentHashMap.newKeySet();

        private static final Map<Long, MessageObject> pendingDel = new ConcurrentHashMap();

        private static volatile boolean insideStamp = false;

        private static float cachedDelOp = 0.6f;

        private static long cachedDelOpTs = 0;

        private static volatile boolean settingsErrored = false;

        private final ArrayList<XC_MethodHook.Unhook> hooks = new ArrayList<>();

        private ArrayList<Pattern> rxCache = new ArrayList<>();

        private final NflSelector nflSelector = new NflSelector();

        private final ArrayList<FilterRule> rxRules = new ArrayList<>();

        private volatile boolean updatesHooked = false;
        private volatile boolean premHooked = false;
        private volatile boolean flagHooked = false;
        private volatile boolean onceHooked = false;
        private volatile boolean storySaveHooked = false;
        private volatile boolean noFwdHooked = false;
        private volatile boolean filterShadowbanHooked = false;
        private volatile boolean formatStatusHooked = false;
        private volatile boolean ownProfileHooked = false;
        private volatile boolean simpleTextHooked = false;
        private volatile boolean localReadHooked = false;
        private volatile boolean drawOutboundsHooked = false;
        private volatile boolean hideAdsHooked = false;
        private volatile boolean hideFeedAdsHooked = false;
        private volatile boolean setMsgHooked = false;
        private volatile boolean measureTimeHooked = false;
        private volatile boolean nflHooked = false;
        private volatile boolean nflLimitHooked = false;
        private volatile boolean schedHooked = false;
        private volatile boolean sendReqHooked = false;
        private volatile boolean channelTitleHooked = false;

        private static Set<String> mSet(Object... args) {

            HashSet<String> s = new HashSet<>(args.length);

            for (Object o : args) s.add((String) o);

            return Collections.unmodifiableSet(s);

        }

        private static Set<String> mSet2(Object... args) {

            return mSet(args);

        }

        private static Set<String> mSet3(Object... args) {

            return mSet(args);

        }

        private static Set<String> mSet4(Object... args) {

            return mSet(args);

        }

        static float access$3600() {

            return delOp();

        }

        public void init() {

            try {

                rebuildRegex();

                go();

            } catch (Exception e) {

                Main.err("hkInit", e);

            }

        }

        public void rebuildRegex() {

            ArrayList<Pattern> arrayList = new ArrayList<>();

            if (Main.db != null) {

                Iterator<String> it = Main.db.getRegex().iterator();

                while (it.hasNext()) {

                    try {

                        arrayList.add(Pattern.compile(it.next(), 10));

                    } catch (Exception e) {

                    }

                }

            }

            this.rxCache = arrayList;

        }

        

        

        public static class FilterRule {

            boolean channelOnly;

            boolean inverted;

            Pattern pattern;

            private FilterRule() {

            }

        }

        public void handleSyncFilters(String str) {

            try {

                synchronized (this.rxRules) {

                    this.rxRules.clear();

                    if (str != null && !str.isEmpty()) {

                        JSONArray jSONArray = new JSONArray(str);

                        for (int i = 0; i < jSONArray.length(); i++) {

                            try {

                                JSONObject jSONObject = jSONArray.getJSONObject(i);

                                if (jSONObject.optBoolean("enabled", true)) {

                                    String optString = jSONObject.optString("expression", "");

                                    if (!optString.isEmpty()) {

                                        Pattern compile = Pattern.compile(optString, 2);

                                        FilterRule filterRule = new FilterRule();

                                        filterRule.pattern = compile;

                                        filterRule.inverted = jSONObject.optBoolean("inverted", false);

                                        filterRule.channelOnly = jSONObject.optBoolean("channels_only", false);

                                        this.rxRules.add(filterRule);

                                    }

                                }

                            } catch (Exception e) {

                            }

                        }

                    }

                }

            } catch (Exception e2) {

                Main.err("syncF", e2);

            }

            ensureDynamicHooks();

        }

        

        public boolean isCurrentChannel() {

            Object chat;

            try {

                long currentDialogId = getCurrentDialogId();

                if (currentDialogId < 0 && (chat = getChatCompat(MessagesController.getInstance(UserConfig.selectedAccount), -currentDialogId)) != null) {

                    return chatIsChannel(chat);

                }

                return false;

            } catch (Exception e) {

                return false;

            }

        }

        private void hkChatMenu3dot() {

            try {

                this.hooks.add(XposedBridge.hookMethod(ChatActivity.class.getDeclaredMethod("onResume", new Class[0]), new XC_MethodHook() {

                    public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {

                        try {

                            ChatActivity chatActivity = (ChatActivity) methodHookParam.thisObject;

                            if (Main.injectedMenus.get(chatActivity) == null) {

                                HookManager.inject3DotMenu(chatActivity);

                            }

                            HookManager.refreshDeletedOpacityOnResume(chatActivity);

                        } catch (Throwable th) {

                        }

                    }

                }));

            } catch (Exception e) {

                Main.err("hk3dotResume", e);

            }

        }

        

        private static void refreshDeletedOpacityOnResume(final ChatActivity ca) {
            try {
                if (ca == null || Main.cfg == null || !Main.cfg.b("del_show_opacity", true) || Main.deletedStore.isEmpty()) {
                    return;
                }
                long did = ca.getDialogId();
                if (did == 0L || !Main.hasDeletedForDialog(did)) {
                    return;
                }
                final RecyclerListView lv = ca.getChatListView();
                if (lv == null) {
                    return;
                }
                final Runnable apply = new Runnable() {
                    @Override
                    public void run() {
                        try {
                            if (Main.cfg == null || !Main.cfg.b("del_show_opacity", true) || Main.deletedStore.isEmpty()) {
                                return;
                            }
                            float delAlpha = delOp();
                            int count = lv.getChildCount();
                            for (int i = 0; i < count; i++) {
                                View child = lv.getChildAt(i);
                                if (!(child instanceof ChatMessageCell)) {
                                    continue;
                                }
                                ChatMessageCell cell = (ChatMessageCell) child;
                                MessageObject mo = cell.getMessageObject();
                                if (mo == null) {
                                    continue;
                                }
                                boolean isDel = isCellDeleted(cell, mo);
                                float a = isDel ? delAlpha : 1.0f;
                                try {
                                    cell.setTransitionAlpha(a);
                                } catch (Throwable ignored) {}
                                try {
                                    cell.setAlpha(a);
                                } catch (Throwable ignored) {}
                                if (isDel) {
                                    cell.invalidate();
                                }
                            }
                        } catch (Throwable ignored) {}
                    }
                };
                apply.run();
                lv.post(apply);
            } catch (Throwable ignored) {}
        }

        public static void inject3DotMenu(final ChatActivity chatActivity) {

            Object obj = null;

            Theme.ResourcesProvider resourcesProvider = null;

            int i = 0;

            String string = "";

            try {

                if (Main.injectedMenus.put(chatActivity, true) != null) {

                    return;

                }

                Object obj2 = Main.gf(chatActivity, "headerItem");

                if (!(obj2 instanceof ActionBarMenuItem)) {

                    Main.injectedMenus.remove(chatActivity);

                    return;

                }

                final ActionBarMenuItem actionBarMenuItem = (ActionBarMenuItem) obj2;

                for (int ci = 0; ci < actionBarMenuItem.getChildCount(); ci++) {

                    View child = actionBarMenuItem.getChildAt(ci);

                    if (child instanceof ActionBarMenuSubItem) {

                        for (int ti = 0; ti < ((ViewGroup) child).getChildCount(); ti++) {

                            if (((ViewGroup) child).getChildAt(ti) instanceof TextView) {

                                CharSequence t = ((TextView) ((ViewGroup) child).getChildAt(ti)).getText();

                                if (t != null && t.toString().contains("ExteraMax")) {

                                    Main.injectedMenus.remove(chatActivity);

                                    Main.injectedMenuIds.remove(Long.valueOf(chatActivity.getDialogId()));

                                    return;

                                }

                            }

                        }

                    }

                }

                try {

                    Object invoke = ActionBarMenuItem.class.getMethod("getPopupLayout", new Class[0]).invoke(actionBarMenuItem, new Object[0]);

                    Object result = invoke != null ? invoke.getClass().getMethod("getSwipeBack", new Class[0]).invoke(invoke, new Object[0]) : null;

                    obj = result;

                } catch (Throwable th) {

                    obj = null;

                }

                try {

                    resourcesProvider = chatActivity.getResourceProvider();

                } catch (Throwable th2) {

                    resourcesProvider = null;

                }

                Class<?> cls = Class.forName("org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout");

                Object newInstance = cls.getConstructor(Context.class, Integer.TYPE, Theme.ResourcesProvider.class).newInstance(chatActivity.getContext(), 0, resourcesProvider);

                try {

                    cls.getMethod("setFitItems", Boolean.TYPE).invoke(newInstance, true);

                } catch (Throwable th3) {

                }

                ViewGroup viewGroup = (ViewGroup) newInstance;

                if (obj != null) {

                    final Object swipeBack = obj;

                    try {

                        string = getStrCompat("Back", "Back");

                    } catch (Throwable th4) {

                    }

                    ActionBarMenuItem.addItem(viewGroup, resDrawable("msg_arrow_back"), string, false, resourcesProvider).setOnClickListener(new View.OnClickListener() {

                        @Override

                        public final void onClick(View view) {

                            HookManager.lambda$inject3DotMenu$0(swipeBack, view);

                        }

                    });

                }

                try {

                    i = CLS_R_DRAWABLE.getField("msg_eye").getInt(null);

                } catch (Throwable th5) {

                    try {

                        i = CLS_R_DRAWABLE.getField("msg_document").getInt(null);

                    } catch (Throwable th6) {

                        i = 0;

                    }

                }

                ActionBarMenuItem.addItem(viewGroup, resDrawable("msg_archive_hide"), tr("Посмотреть удалёнки","View deleted"), false, resourcesProvider).setOnClickListener(new View.OnClickListener() {

                    @Override

                    public final void onClick(View view) {

                        HookManager.lambda$inject3DotMenu$1(actionBarMenuItem, chatActivity, view);

                    }

                });

                ActionBarMenuItem.addItem(viewGroup, resDrawable("msg_edit"), tr("Изменённые сообщения","Edited messages"), false, resourcesProvider).setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        try {
                            actionBarMenuItem.closeSubMenu();
                            Main.openEditedMessages(chatActivity);
                        } catch (Throwable ignored) {}
                    }
                });

                ActionBarMenuItem.addItem(viewGroup, resDrawable("msg_delete_filled"), tr("Очистить удалёнки","Clear deleted"), false, resourcesProvider).setOnClickListener(new View.OnClickListener() {

                    @Override

                    public final void onClick(View view) {

                        HookManager.lambda$inject3DotMenu$2(actionBarMenuItem, chatActivity, view);

                    }

                });

                ActionBarMenuItem.addItem(viewGroup, resDrawable("msg_delete"), tr("Очистить ВСЕ удалёнки", "Clear ALL deleted"), false, resourcesProvider).setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        try {
                            actionBarMenuItem.closeSubMenu();
                            HookManager.confirmPurgeAll3dot(chatActivity);
                        } catch (Throwable ignored) {}
                    }
                });

                ActionBarMenuItem.addItem(viewGroup, resDrawable("msg_retry"), tr("Синхронизировать чат","Sync chat"), false, resourcesProvider).setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        try {
                            actionBarMenuItem.closeSubMenu();
                            Main.reloadChatFromCloud(chatActivity);
                        } catch (Throwable ignored) {}
                    }
                });

                ActionBarMenuItem.addItem(viewGroup, resDrawable("msg_retry"), tr("Синхронизировать все чаты","Sync all chats"), false, resourcesProvider).setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        try {
                            actionBarMenuItem.closeSubMenu();
                            Main.syncAllChatsFromCloud(null);
                        } catch (Throwable ignored) {}
                    }
                });

                final ActionBarMenuSubItem addSwipeBackItem = actionBarMenuItem.addSwipeBackItem(i, (Drawable) null, "ExteraMax", (View) newInstance);

                final View subMenuView = (View) newInstance;

                addSwipeBackItem.setOnClickListener(new View.OnClickListener() {

                    @Override

                    public final void onClick(View view) {

                        HookManager.lambda$inject3DotMenu$3(actionBarMenuItem, chatActivity, subMenuView, addSwipeBackItem, view);

                    }

                });

            } catch (Throwable th7) {

                Main.err("inj3dot", new Exception(th7));

            }

        }

        static void lambda$inject3DotMenu$0(Object obj, View view) {

            try {

                ((PopupSwipeBackLayout) obj).closeForeground();

            } catch (Throwable th) {

            }

        }

        static void lambda$inject3DotMenu$1(ActionBarMenuItem actionBarMenuItem, ChatActivity chatActivity, View view) {

            try {

                actionBarMenuItem.closeSubMenu();

                Main.openDeletedMessages(chatActivity);

            } catch (Throwable th) {
                Main.err("openDeleted1", new Exception(th));
            }

        }

        static void lambda$inject3DotMenu$2(ActionBarMenuItem actionBarMenuItem, ChatActivity chatActivity, View view) {

            try {

                actionBarMenuItem.closeSubMenu();

                confirmPurge3dot(chatActivity);

            } catch (Throwable th) {

            }

        }

        static void lambda$inject3DotMenu$3(ActionBarMenuItem actionBarMenuItem, ChatActivity chatActivity, View subMenuView, ActionBarMenuSubItem actionBarMenuSubItem, View view) {
            try {
                boolean isSaved = false;
                try {
                    long myId = UserConfig.getInstance(chatActivity.getCurrentAccount()).getClientUserId();
                    isSaved = (myId != 0 && chatActivity.getDialogId() == myId);
                } catch (Throwable ignored) {}

                boolean hasSwipe = false;
                try {
                    Field fOpen = ActionBarMenuSubItem.class.getDeclaredField("openSwipeBackLayout");
                    fOpen.setAccessible(true);
                    hasSwipe = (fOpen.get(actionBarMenuSubItem) != null) && (subMenuView != null && subMenuView.getParent() != null);
                } catch (Throwable ignored) {}

                if (!isSaved && hasSwipe) {
                    actionBarMenuSubItem.openSwipeBack();
                    return;
                }
            } catch (Throwable ignored) {}

            try { actionBarMenuItem.closeSubMenu(); } catch (Throwable ignored) {}
            show3DotFallbackDialog(chatActivity);
        }

        private static void show3DotFallbackDialog(final ChatActivity chatActivity) {
            try {
                if (chatActivity == null) return;
                Context ctx = chatActivity.getContext();
                if (ctx == null) return;
                CharSequence[] items = new CharSequence[]{
                    tr("Посмотреть удалёнки", "View deleted"),
                    tr("Изменённые сообщения", "Edited messages"),
                    tr("Очистить удалёнки", "Clear deleted"),
                    tr("Очистить ВСЕ удалёнки", "Clear ALL deleted"),
                    tr("Синхронизировать чат", "Sync chat"),
                    tr("Синхронизировать все чаты", "Sync all chats")
                };
                org.telegram.ui.ActionBar.AlertDialog.Builder b = new org.telegram.ui.ActionBar.AlertDialog.Builder(ctx, chatActivity.getResourceProvider());
                b.setTitle("ExteraMax");
                b.setItems(items, (dlg, which) -> {
                    try {
                        if (which == 0) Main.openDeletedMessages(chatActivity);
                        else if (which == 1) Main.openEditedMessages(chatActivity);
                        else if (which == 2) confirmPurge3dot(chatActivity);
                        else if (which == 3) confirmPurgeAll3dot(chatActivity);
                        else if (which == 4) Main.reloadChatFromCloud(chatActivity);
                        else if (which == 5) Main.syncAllChatsFromCloud(null);
                    } catch (Throwable ignored) {}
                });
                chatActivity.showDialog(b.create());
            } catch (Throwable t) {
                Main.err("3dotDlg", new Exception(t));
            }
        }

        private static void confirmPurge3dot(ChatActivity chatActivity) {

            long dialogRef;

            try {

                Field declaredField = ChatActivity.class.getDeclaredField("dialog_id");

                declaredField.setAccessible(true);

                dialogRef = declaredField.getLong(chatActivity);

            } catch (Exception e) {

                dialogRef = 0;

            }

            final long j = dialogRef;

            if (j == 0) {

                return;

            }

try {

                Context context = chatActivity.getContext();

                if (context == null) {

                    return;

                }

                org.telegram.ui.ActionBar.AlertDialog.Builder builder = new org.telegram.ui.ActionBar.AlertDialog.Builder(context);

                builder.setTitle("ExteraMax");

                builder.setMessage(tr("Удалить все сохранённые удалённые сообщения в этом чате?","Delete all saved deleted messages in this chat?"));

                builder.setPositiveButton(tr("Удалить","Delete"), (dialog, which) -> {

                    try {

                        dialog.dismiss();

                        Main.purgeChatDeleted(j);

                        Main.refreshCells();

                    } catch (Exception e2) {}

                });

                builder.setNegativeButton("Отмена", (dialog, which) -> dialog.dismiss());

                org.telegram.ui.ActionBar.AlertDialog dlg = builder.create();
                chatActivity.showDialog(dlg);
                Main.styleAlertDialogButtonsM3(dlg, M3Palette.resolve(context), true);

            } catch (Exception e2) {

                Main.err("purge3d", e2);

            }

        }

        private static void confirmPurgeAll3dot(final ChatActivity chatActivity) {
            try {
                Context context = chatActivity.getContext();
                if (context == null) return;
                org.telegram.ui.ActionBar.AlertDialog.Builder builder = new org.telegram.ui.ActionBar.AlertDialog.Builder(context);
                builder.setTitle("ExteraMax");
                builder.setMessage("Вы уверены, что хотите полностью очистить данные обо ВСЕХ сохранённых удалённых сообщениях во всех чатах?");
                builder.setPositiveButton("Очистить всё", (dialog, which) -> {
                    try {
                        dialog.dismiss();
                        Main.clearAllDeletedData(() -> {
                            try {
                                BulletinFactory.of(chatActivity).createSuccessBulletin(tr("Все сохранённые удалёнки очищены","All saved deleted cleared")).show();
                            } catch (Throwable ignored) {}
                        });
                    } catch (Exception ignored) {}
                });
                builder.setNegativeButton("Отмена", (dialog, which) -> dialog.dismiss());
                org.telegram.ui.ActionBar.AlertDialog dlg = builder.create();
                chatActivity.showDialog(dlg);
                Main.styleAlertDialogButtonsM3(dlg, M3Palette.resolve(context), true);
            } catch (Exception e) {
                Main.err("purgeAll3d", e);
            }
        }

                // ==================== Hooks: Shadowban, Filters, GifReupload ====================
        private void hkShadowbanDataHooks() {
            try {
                // MessagesController.getDialogs(int folderId)
                Method mGetDialogs = MessagesController.class.getDeclaredMethod("getDialogs", Integer.TYPE);
                mGetDialogs.setAccessible(true);
                this.hooks.add(XposedBridge.hookMethod(mGetDialogs, new XC_MethodHook() {
                    @Override
                    public void afterHookedMethod(MethodHookParam param) {
                        try {
                            if (ShadowbanStore.isEmpty()) return;
                            Object res = param.getResult();
                            if (res instanceof ArrayList) {
                                ArrayList list = (ArrayList) res;
                                ArrayList filtered = null;
                                for (int i = 0; i < list.size(); i++) {
                                    Object o = list.get(i);
                                    boolean hide = false;
                                    if (isInst(o, CLS_DIALOG)) {
                                        if (ShadowbanStore.hidesDialog(gl(o, "id", 0L))) {
                                            hide = true;
                                        }
                                    }
                                    if (hide) {
                                        if (filtered == null) {
                                            filtered = new ArrayList(list.size());
                                            for (int j = 0; j < i; j++) {
                                                filtered.add(list.get(j));
                                            }
                                        }
                                    } else if (filtered != null) {
                                        filtered.add(o);
                                    }
                                }
                                if (filtered != null) {
                                    param.setResult(filtered);
                                }
                            }
                        } catch (Throwable t) {}
                    }
                }));

                // NotificationsController.processNewMessages
                for (Method m : NotificationsController.class.getDeclaredMethods()) {
                    if ("processNewMessages".equals(m.getName())) {
                        m.setAccessible(true);
                        this.hooks.add(XposedBridge.hookMethod(m, new XC_MethodHook() {
                            @Override
                            public void beforeHookedMethod(MethodHookParam param) {
                                try {
                                    if (ShadowbanStore.isEmpty()) return;
                                    Object arg0 = param.args[0];
                                    if (arg0 instanceof ArrayList) {
                                        ArrayList list = (ArrayList) arg0;
                                        for (int i = list.size() - 1; i >= 0; i--) {
                                            Object o = list.get(i);
                                            if (o instanceof MessageObject) {
                                                MessageObject mo = (MessageObject) o;
                                                if (!mo.isOut()) {
                                                    long from = mo.getFromChatId();
                                                    if (ShadowbanStore.hidesInGroups(from) || (mo.getDialogId() > 0 && ShadowbanStore.hidesDialog(from))) {
                                                        list.remove(i);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } catch (Throwable t) {}
                            }
                        }));
                        break;
                    }
                }
            } catch (Throwable t) {
                Main.err("hkShadowbanData", new Exception(t));
            }
        }

        private void hkShadowbanProfileMenu() {
            try {
                // ProfileActivity.createActionBarMenu
                for (Method m : ProfileActivity.class.getDeclaredMethods()) {
                    if ("createActionBarMenu".equals(m.getName())) {
                        m.setAccessible(true);
                        this.hooks.add(XposedBridge.hookMethod(m, new XC_MethodHook() {
                            @Override
                            public void afterHookedMethod(MethodHookParam param) {
                                try {
                                    final ProfileActivity profile = (ProfileActivity) param.thisObject;
                                    Object rawUid = Main.gf(profile, "userId");
                                    if (!(rawUid instanceof Number)) rawUid = Main.gf(profile, "user_id");
                                    if (!(rawUid instanceof Number)) return;
                                    final long userId = ((Number) rawUid).longValue();
                                    if (userId <= 0) return;

                                    Object rawOther = Main.gf(profile, "otherItem");
                                    if (!(rawOther instanceof org.telegram.ui.ActionBar.ActionBarMenuItem)) return;
                                    final org.telegram.ui.ActionBar.ActionBarMenuItem otherItem = (org.telegram.ui.ActionBar.ActionBarMenuItem) rawOther;

                                    final boolean isBanned = ShadowbanStore.map.containsKey(Long.valueOf(userId));
                                    String title = isBanned ? tr("Убрать из теневого бана","Remove from shadowban") : tr("В теневой бан","Shadowban");
                                    int icon = isBanned ? resDrawable("msg_block2") : resDrawable("msg_block");

                                    otherItem.addSubItem(889301, icon, title).setOnClickListener(new View.OnClickListener() {
                                        @Override
                                        public void onClick(View v) {
                                            otherItem.closeSubMenu();
                                            if (isBanned) {
                                                ShadowbanStore.remove(userId);
                                                BaseFragment frag = LaunchActivity.getLastFragment();
                                                if (frag != null) {
                                                    BulletinFactory.of(frag).createSuccessBulletin(tr("Убран из теневого бана","Removed from shadowban")).show();
                                                }
                                            } else {
                                                showShadowbanDialog(profile.getParentActivity(), userId);
                                            }
                                        }
                                    });
                                } catch (Throwable t) {}
                            }
                        }));
                        break;
                    }
                }
            } catch (Throwable t) {
                Main.err("hkShadowban", new Exception(t));
            }
        }

        private static void showShadowbanDialog(Context context, final long userId) {
            if (context == null) return;
            try {
                final M3Palette pal = M3Palette.resolve(context);
                int ripple = (pal.onSurface & 0x00FFFFFF) | 0x1F000000;
                org.telegram.ui.ActionBar.AlertDialog.Builder builder = new org.telegram.ui.ActionBar.AlertDialog.Builder(context);
                builder.setTitle(tr("Теневой бан","Shadowban"));

                LinearLayout layout = new LinearLayout(context);
                layout.setOrientation(LinearLayout.VERTICAL);
                layout.setPadding(AndroidUtilities.dp(16), AndroidUtilities.dp(8), AndroidUtilities.dp(16), AndroidUtilities.dp(8));

                final boolean[] hideDialog = new boolean[]{true};
                final boolean[] hideInGroups = new boolean[]{true};

                org.telegram.ui.Cells.TextCheckCell checkDialog = new org.telegram.ui.Cells.TextCheckCell(context);
                checkDialog.setTextAndCheck(tr("Скрыть диалог","Hide dialog"), hideDialog[0], false);
                checkDialog.setBackground(Main.createM3Ripple(pal.surfaceContainerHigh, ripple, 18, 6, 0));
                checkDialog.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        try { v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP); } catch (Throwable ignored) {}
                        hideDialog[0] = !hideDialog[0];
                        ((org.telegram.ui.Cells.TextCheckCell) v).setChecked(hideDialog[0]);
                    }
                });
                LinearLayout.LayoutParams lp1 = new LinearLayout.LayoutParams(-1, -2);
                lp1.bottomMargin = AndroidUtilities.dp(3);
                layout.addView(checkDialog, lp1);

                org.telegram.ui.Cells.TextCheckCell checkGroups = new org.telegram.ui.Cells.TextCheckCell(context);
                checkGroups.setTextAndCheck(tr("Скрыть сообщения в группах","Hide in groups"), hideInGroups[0], false);
                checkGroups.setBackground(Main.createM3Ripple(pal.surfaceContainerHigh, ripple, 6, 18, 0));
                checkGroups.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        try { v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP); } catch (Throwable ignored) {}
                        hideInGroups[0] = !hideInGroups[0];
                        ((org.telegram.ui.Cells.TextCheckCell) v).setChecked(hideInGroups[0]);
                    }
                });
                layout.addView(checkGroups, new LinearLayout.LayoutParams(-1, -2));

                builder.setView(layout);
                builder.setPositiveButton(tr("Забанить","Ban"), (d, which) -> {
                    ShadowbanStore.add(userId, hideDialog[0], hideInGroups[0]);
                    BaseFragment frag = LaunchActivity.getLastFragment();
                    if (frag != null) {
                        BulletinFactory.of(frag).createSuccessBulletin(tr("Добавлен в теневой бан","Added to shadowban")).show();
                    }
                });
                builder.setNegativeButton(tr("Отмена", "Cancel"), null);
                org.telegram.ui.ActionBar.AlertDialog dlg = builder.create();
                dlg.show();
                Main.styleAlertDialogButtonsM3(dlg, pal, true);
            } catch (Throwable t) {
                Main.err("showShadowbanDlg", new Exception(t));
            }
        }

        private void hkMessageFilters() {
            try {
                // DialogCell.buildLayout()
                Method mBuildLayout = org.telegram.ui.Cells.DialogCell.class.getDeclaredMethod("buildLayout");
                mBuildLayout.setAccessible(true);
                Field fMsgTmp = null;
                try {
                    fMsgTmp = org.telegram.ui.Cells.DialogCell.class.getDeclaredField("message");
                    fMsgTmp.setAccessible(true);
                } catch (Throwable ignored) {}
                final Field fMsg = fMsgTmp;
                this.hooks.add(XposedBridge.hookMethod(mBuildLayout, new XC_MethodHook() {
                    @Override
                    public void beforeHookedMethod(MethodHookParam param) {
                        try {
                            if (fMsg == null || (ShadowbanStore.isEmpty() && RegexFiltersStore.isEmpty())) return;
                            MessageObject mo = (MessageObject) fMsg.get(param.thisObject);
                            if (mo != null && !mo.isOut()) {
                                boolean inGroup = mo.getDialogId() < 0;
                                boolean hidden = (inGroup && ShadowbanStore.hidesInGroups(mo.getFromChatId())) || RegexFiltersStore.isFiltered(mo);
                                if (hidden) {
                                    mo.messageText = tr("Сообщение отфильтровано","Message filtered");
                                    mo.messageTextShort = null;
                                    if (mo.caption != null) mo.caption = "Сообщение отфильтровано";
                                }
                            }
                        } catch (Throwable t) {}
                    }
                }));

                // ChatActivity.didReceivedNotification for messagesDidLoad
                Method mDidRec = ChatActivity.class.getDeclaredMethod("didReceivedNotification", Integer.TYPE, Integer.TYPE, Object[].class);
                mDidRec.setAccessible(true);
                this.hooks.add(XposedBridge.hookMethod(mDidRec, new XC_MethodHook() {
                    @Override
                    public void beforeHookedMethod(MethodHookParam param) {
                        try {
                            int id = ((Integer) param.args[0]).intValue();
                            if (id == NotificationCenter.messagesDidLoad) {
                                if (ShadowbanStore.isEmpty() && RegexFiltersStore.isEmpty()) return;
                                Object[] args = (Object[]) param.args[2];
                                if (args != null && args.length >= 3 && (args[2] instanceof ArrayList)) {
                                    ArrayList list = (ArrayList) args[2];
                                    for (int i = list.size() - 1; i >= 0; i--) {
                                        Object o = list.get(i);
                                        if (o instanceof MessageObject) {
                                            MessageObject mo = (MessageObject) o;
                                            if (!mo.isOut()) {
                                                boolean inGroup = mo.getDialogId() < 0;
                                                if ((inGroup && ShadowbanStore.hidesInGroups(mo.getFromChatId())) || RegexFiltersStore.isFiltered(mo)) {
                                                    list.remove(i);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } catch (Throwable t) {}
                    }
                }));
            } catch (Throwable t) {
                Main.err("hkMsgFilters", new Exception(t));
            }
        }

        private void hkGifReuploader() {
            try {
                for (Method m : MessagesController.class.getDeclaredMethods()) {
                    if ("saveGif".equals(m.getName()) && m.getParameterTypes().length == 2) {
                        m.setAccessible(true);
                        this.hooks.add(XposedBridge.hookMethod(m, new XC_MethodHook() {
                            @Override
                            public void beforeHookedMethod(MethodHookParam param) {
                                try {
                                    if (!Main.cfg.b("gif_reuploader", true)) return;
                                    Object parent = param.args[0];
                                    Object doc = param.args[1];
                                    MessageObject mo = parent instanceof MessageObject ? (MessageObject) parent : null;
                                    if (mo != null && doc != null && GifReuploader.needsReupload(mo, doc)) {
                                        param.setResult(null);
                                        GifReuploader.reupload(mo, doc);
                                    }
                                } catch (Throwable t) {
                                    Main.err("saveGifHook", new Exception(t));
                                }
                            }
                        }));
                        break;
                    }
                }
            } catch (Throwable t) {
                Main.err("hkGifReup", new Exception(t));
            }
        }

    private static void initDeletedIcon(Context ctx) {
        Main.initDelIcon();
    }

private void go() throws Exception {

            initDeletedIcon(ApplicationLoader.applicationContext);

            if (Main.H != null) {

                Main.H.postDelayed(new Runnable() {

                    @Override

                    public void run() {

                        if (Main.loaded && !sendReqHooked) {

                            sendReqHooked = true;

                            hkSendReq();

                        }

                    }

                }, 15000L);

            }

            hkMarkDel();

            hkProcDel();

            hkReplaceMsg();

            hkDelMsgs();

            hkShadowbanProfileMenu();

            hkGifReuploader();

            hkCanDel();

            hkCreateMenu();

            hkMenu();

            hkOpt();

            hkOutgoingParams();

            hkSendCancel();

            hkNotif();

            hkSettingsEntry();

            hkChatMenu3dot();

            ensureDynamicHooks();

        }

        public synchronized void ensureDynamicHooks() {

            if (Main.cfg == null) {

                return;

            }

            try {

                if (!updatesHooked && (Main.cfg.b("presence_track", false) || Main.cfg.b("save_last_online", false))) {

                    updatesHooked = true;

                    hkUpdates();

                }

                if (!channelTitleHooked && Main.cfg.b("track_channel_title", false)) {

                    channelTitleHooked = true;

                    Main.loadChannelTitlesAsync();

                    hkChannelTitle();

                }

                if (!Main.presenceLoopStarted && (Main.cfg.b("presence_track", false) || Main.cfg.b("save_last_online", false))) {

                    Main.presenceLoopStarted = true;

                    Main.loadPresence();

                    Main.startPresenceLoop();

                }

                if (!premHooked && Main.cfg.b("fake_premium", false)) {

                    premHooked = true;

                    hkPrem();

                }

                if (!flagHooked && Main.cfg.b("allow_screenshots", false)) {

                    flagHooked = true;

                    hkFlag();

                }

                if (!onceHooked && Main.cfg.b("keep_once", false)) {

                    onceHooked = true;

                    hkOnce();

                    hkCheckDel();

                }

                if (!storySaveHooked && Main.cfg.b("bypass_story_save", false)) {

                    storySaveHooked = true;

                    hkStorySave();

                }

                if (!noFwdHooked && Main.cfg.b("bypass_noforward", false)) {

                    noFwdHooked = true;

                    hkCanFwd();

                    hkNoFwdBypass();

                }

                if (!filterShadowbanHooked && (!ShadowbanStore.isEmpty() || !RegexFiltersStore.isEmpty() || !this.rxRules.isEmpty())) {

                    filterShadowbanHooked = true;

                    hkShadowbanDataHooks();

                    hkMessageFilters();

                    hkNewMsg();

                }

                if (!formatStatusHooked && (Main.cfg.b("save_last_online", false) || Main.cfg.isGhost())) {

                    formatStatusHooked = true;

                    hkFormatUserStatus();

                }

                if (!ownProfileHooked && Main.cfg.isGhost()) {

                    ownProfileHooked = true;

                    hkOwnProfileStatus();

                }

                if (!localReadHooked && (Main.cfg.isGhost() || Main.cfg.factive("ghost_no_read", 1))) {

                    localReadHooked = true;

                    hkLocalRead();

                }

                if (!drawOutboundsHooked && Main.cfg.b("del_show_opacity", true) && !Main.deletedStore.isEmpty()) {

                    drawOutboundsHooked = true;

                    hkDrawOutbounds();

                }

                if (!hideAdsHooked && Main.cfg.b("hide_ads", true)) {

                    hideAdsHooked = true;

                    hkHideAdsOnly();

                }

                if (!hideFeedAdsHooked && Main.cfg.b("hide_feed_ads", true)) {

                    hideFeedAdsHooked = true;

                    hkHideFeedAdsOnly();

                }

                if (!setMsgHooked && (!Main.deletedStore.isEmpty() || Main.cfg.b("presence_track", false) || Main.cfg.b("save_last_online", false))) {

                    setMsgHooked = true;

                    hkSetMsg();

                }

                if (!measureTimeHooked && !Main.deletedStore.isEmpty()) {

                    measureTimeHooked = true;

                    hkMeasureTime();

                }

                if (!nflHooked && Main.cfg.b("no_forward_limit", false)) {

                    nflHooked = true;

                    hkNoForwardLimit();

                }

                if (!schedHooked && Main.cfg.b("use_scheduled", false)) {

                    schedHooked = true;

                    hkSchedNoRedirect();

                }

            } catch (Throwable t) {

                Main.err("ensureDyn", new Exception(t));

            }

        }

        public synchronized void ensureDeletedCellHooks() {

            try {

                if (!setMsgHooked) {

                    setMsgHooked = true;

                    hkSetMsg();

                }

                if (!measureTimeHooked) {

                    measureTimeHooked = true;

                    hkMeasureTime();

                }

                if (!drawOutboundsHooked && Main.cfg != null && Main.cfg.b("del_show_opacity", true)) {

                    drawOutboundsHooked = true;

                    hkDrawOutbounds();

                }

            } catch (Throwable ignored) {}

        }

        

        public static long dpk(long j, int i) {

            return (j << 32) ^ (i & 4294967295L);

        }

        private static void ef() {
            if (fInit) {
                return;
            }
            fInit = true;
            try {
                fTs = ChatMessageCell.class.getDeclaredField("currentTimeString");
                fTs.setAccessible(true);
            } catch (Exception e) {
                fTs = null;
            }
            try {
                fTw = ChatMessageCell.class.getDeclaredField("timeTextWidth");
                fTw.setAccessible(true);
            } catch (Exception e) {
                fTw = null;
            }
            try {
                fW = ChatMessageCell.class.getDeclaredField("timeWidth");
                fW.setAccessible(true);
            } catch (Exception e) {
                fW = null;
            }
            try {
                fTp = Theme.class.getDeclaredField("chat_timePaint");
                fTp.setAccessible(true);
            } catch (Exception e) {
                fTp = null;
            }
            try {
                fPmReadDateExpirePeriod = MessagesController.class.getDeclaredField("pmReadDateExpirePeriod");
                fPmReadDateExpirePeriod.setAccessible(true);
            } catch (Exception e) {
                fPmReadDateExpirePeriod = null;
            }
        }

        public static float delOp() {

            long currentTimeMillis = System.currentTimeMillis();

            if (currentTimeMillis - cachedDelOpTs > 2000) {

                if (Main.cfg.b("del_show_opacity", true)) {

                    int level = Main.cfg.i("del_opacity_level", 60);

                    if (level >= 0 && level <= 4) {

                        // старые пресеты (0..4) — миграция на проценты

                        cachedDelOp = new float[]{1.0f, 0.8f, 0.6f, 0.4f, 0.2f}[level];

                    } else {

                        cachedDelOp = Math.max(5, Math.min(100, level)) / 100f;

                    }

                } else {

                    cachedDelOp = 1.0f;

                }

                cachedDelOpTs = currentTimeMillis;

            }

            return cachedDelOp;

        }

        /* Принудительный сброс кэша прозрачности удалёнки.

           Нужен для экрана настроек (DeletedCustomizeFragment), где предпросмотр

           должен отражать изменение прозрачности мгновенно, а не раз в 2 секунды. */

        static void invalidateDelOpCache() {

            cachedDelOpTs = 0;

        }

        private static void markCellDeleted(ChatMessageCell chatMessageCell, boolean z) {

            int identityHashCode = System.identityHashCode(chatMessageCell);

            if (z) {

                deletedCellIds.add(Integer.valueOf(identityHashCode));

                if (deletedCellIds.size() > 500) {

                    deletedCellIds.clear();

                    return;

                }

                return;

            }

            deletedCellIds.remove(Integer.valueOf(identityHashCode));

        }

        

        public static boolean isCellMarkedDeleted(ChatMessageCell chatMessageCell) {

            return deletedCellIds.contains(Integer.valueOf(System.identityHashCode(chatMessageCell)));

        }

        // Invisible guard prefix to reliably detect "stamp already inserted" regardless of custom label

        private static final String MARK_GUARD = "\u200b\u2063";

        // Cached stamp spans to avoid recreation on every bind

        private static volatile SpannableStringBuilder cachedTextStamp;

        private static volatile SpannableStringBuilder cachedIconStamp;

        private static volatile int cachedStampWidth;

        private static volatile long cachedStampConfigTs;

        private static volatile String cachedLabel;

        private static volatile int cachedColor;

        private static volatile boolean cachedUseIcon;

        private static void rebuildStampCacheIfNeeded() {

            // Использует те же настройки, что и hkMeasureTime (re:extera приоритет:

            // свой префикс > эмодзи-метка > значок корзины), чтобы список удалёнок

            // выглядел одинаково с чатом.

            long now = System.currentTimeMillis();

            if (now - cachedStampConfigTs < 1000) return;

            String label = deletedMarkText();

            int color = deletedMarkColor();

            long emojiId = deletedMarkEmojiId();

            Drawable icon = Main.getDeletedIcon();

            boolean useIcon = label.isEmpty() && emojiId == 0L;

            if (cachedLabel != null && cachedLabel.equals(label) && cachedColor == color && cachedUseIcon == useIcon) {

                cachedStampConfigTs = now;

                return;

            }

            cachedLabel = label;

            cachedColor = color;

            cachedUseIcon = useIcon;

            TextPaint textPaint = null;
            if (fTp != null) {
                try {
                    textPaint = (TextPaint) fTp.get(null);
                } catch (Throwable ignored) {}
            }

            if (textPaint == null) return;

            if (!label.isEmpty()) {

                SpannableStringBuilder sb = new SpannableStringBuilder(MARK_GUARD + label + " ");

                int guardLen = MARK_GUARD.length();

                if (color != 0) {

                    sb.setSpan(new ForegroundColorSpan(color), guardLen, guardLen + label.length(), 33);

                }

                cachedStampWidth = (int) Math.ceil(textPaint.measureText(label + " "));

                cachedTextStamp = sb;

                cachedIconStamp = null;

            } else if (emojiId != 0L) {

                try {

                    AnimatedEmojiDrawable drawable = AnimatedEmojiDrawable.make(UserConfig.selectedAccount, EMOJI_DRAWABLE_CACHE_MESSAGES, emojiId);

                    SpannableStringBuilder sb = new SpannableStringBuilder(MARK_GUARD + ". ");

                    int guardLen = MARK_GUARD.length();

                    ColoredImageSpan span = new ColoredImageSpan(drawable);

                    span.recolorDrawable = false;

                    span.setRelativeSize(textPaint.getFontMetricsInt());

                    sb.setSpan(span, guardLen, guardLen + 1, 33);

                    Paint.FontMetricsInt fm = textPaint.getFontMetricsInt();

                    cachedStampWidth = Math.abs(fm.descent - fm.ascent) + (int) Math.ceil(textPaint.measureText(" "));

                    cachedIconStamp = sb;

                    cachedTextStamp = null;

                } catch (Throwable t) {

                    cachedIconStamp = null;

                    cachedTextStamp = null;

                }

            } else if (useIcon) {

                if (icon != null) {

                    SpannableStringBuilder sb = new SpannableStringBuilder(MARK_GUARD + "\u2009\u2009");

                    int guardLen = MARK_GUARD.length();

                    DeletedIconSpan span = new DeletedIconSpan(icon, color);

                    span.setRelativeSize(textPaint.getFontMetricsInt());

                    sb.setSpan(span, guardLen, guardLen + 1, 0);

                    Paint.FontMetricsInt fm = textPaint.getFontMetricsInt();

                    cachedStampWidth = Math.abs(fm.descent - fm.ascent) + (int) Math.ceil(textPaint.measureText(" "));

                    cachedIconStamp = sb;

                    cachedTextStamp = null;

                } else {

                    cachedIconStamp = null;

                    cachedTextStamp = null;

                }

            } else {

                cachedIconStamp = null;

                cachedTextStamp = null;

            }

            cachedStampConfigTs = now;

        }

        static void stampCell(ChatMessageCell chatMessageCell, MessageObject messageObject) {

            markCellDeleted(chatMessageCell, true);

            rebuildStampCacheIfNeeded();

            if (fTs == null) return;

            try {

                Object obj = fTs.get(chatMessageCell);

                if (obj == null) return;

                String obj2 = obj.toString();

                if (!obj2.startsWith(MARK_GUARD)) {

                    SpannableStringBuilder stamp = cachedUseIcon ? cachedIconStamp : cachedTextStamp;

                    if (stamp == null) return;

                    int ceil = cachedStampWidth;

                    if (obj instanceof SpannableStringBuilder) {

                        ((SpannableStringBuilder) obj).insert(0, stamp);

                        fTs.set(chatMessageCell, obj);

                    } else {

                        SpannableStringBuilder sb = new SpannableStringBuilder();

                        sb.append(stamp);

                        sb.append(obj2);

                        fTs.set(chatMessageCell, sb);

                    }

                    try {

                        fTw.setInt(chatMessageCell, fTw.getInt(chatMessageCell) + ceil);

                        fW.setInt(chatMessageCell, fW.getInt(chatMessageCell) + ceil);

                    } catch (Exception e2) {}

                    applyAlpha(chatMessageCell);

                    return;

                }

                applyAlpha(chatMessageCell);

            } catch (Exception e3) {}

        }

        static void clearCellMark(ChatMessageCell chatMessageCell) {

            if (isCellMarkedDeleted(chatMessageCell)) {

                markCellDeleted(chatMessageCell, false);

                insideStamp = true;

                try {

                    chatMessageCell.setAlpha(1.0f);

                } finally {

                    insideStamp = false;

                }

            }

        }

        

        public static String extractText(MessageObject messageObject) {

            String str = "";

            try {

                if (messageObject.messageOwner != null && messageObject.messageOwner.message != null && !messageObject.messageOwner.message.isEmpty()) {

                    str = messageObject.messageOwner.message;

                }

            } catch (Exception e) {

            }

            if (str.isEmpty()) {

                try {

                    CharSequence charSequence = messageObject.messageText;

                    if (charSequence != null && charSequence.length() > 0) {

                        str = charSequence.toString();

                    }

                } catch (Exception e2) {

                }

            }

            if (str.isEmpty()) {

                try {

                    CharSequence charSequence2 = messageObject.caption;

                    if (charSequence2 != null && charSequence2.length() > 0) {

                        str = charSequence2.toString();

                    }

                } catch (Exception e3) {

                }

            }

            if (str.isEmpty()) {

                try {

                    if (!messageObject.isSticker() && !messageObject.isAnimatedSticker()) {

                        if (messageObject.isVoice()) {

                            str = "🎤";

                        } else if (messageObject.isRoundVideo()) {

                            str = "📹";

                        } else if (messageObject.isVideo()) {

                            str = "🎥";

                        } else if (messageObject.isGif()) {

                            str = "GIF";

                        } else if (messageObject.isPhoto()) {

                            str = "\u1f5bc";

                        } else if (messageObject.isMusic()) {

                            str = "🎵";

                        } else if (messageObject.getDocument() != null) {

                            str = "📄";

                        }

                    }

                    str = "🎭";

                } catch (Exception e4) {

                }

            }

            if (str.isEmpty() && messageObject.messageOwner != null && messageObject.messageOwner.media != null) {

                str = "📎";

            }

            return str.isEmpty() ? "✉" : str;

        }

        private static void applyAlpha(ChatMessageCell chatMessageCell) {

            float delOp = delOp();

            if (delOp < 1.0f) {

                insideStamp = true;

                try {

                    chatMessageCell.setAlpha(delOp);

                } finally {

                    insideStamp = false;

                }

            }

        }

        

        public static void maybeStamp(ChatMessageCell chatMessageCell, MessageObject messageObject) {

            if (messageObject != null && messageObject.eventId == 1) {

                stampCell(chatMessageCell, messageObject);

                return;

            }

            if (Main.db == null) return;

            if (messageObject != null && (messageObject.isSending() || (messageObject.messageOwner != null && messageObject.messageOwner.send_state != 0))) {

                clearCellMark(chatMessageCell);

                return;

            }

            boolean isMarked = isCellMarkedDeleted(chatMessageCell);

            boolean inRem = Main.db.isRem(messageObject);

            if (!isMarked && messageObject != null && !inRem) {

                return;

            }

            if (!inRem) {

                if (!isMarked) {

                    clearCellMark(chatMessageCell);

                }

            } else {

                stampCell(chatMessageCell, messageObject);

            }

        }

        private void hkSendReq() {

            Method method;

            try {

                Method[] declaredMethods = ConnectionsManager.class.getDeclaredMethods();

                int length = declaredMethods.length;

                int i = 0;

                while (true) {

                    if (i >= length) {

                        method = null;

                        break;

                    }

                    method = declaredMethods[i];

                    if ("sendRequestInternal".equals(method.getName()) && method.getParameterTypes().length >= 5 && TLObject.class.isAssignableFrom(method.getParameterTypes()[0])) {

                        break;

                    }

                    i++;

                }

                if (method == null) {

                    return;

                }

                this.sendReqHook = XposedBridge.hookMethod(method, new XC_MethodHook() {

                    public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {

                        try {

                            // Ghost-режим полностью обрабатывается на python-стороне

                            // (pre_request_hook, перенесено из elyx). Здесь остаётся

                            // только блокировка рекламных запросов.

                            if (methodHookParam.args != null && methodHookParam.args.length >= 1 && isInst(methodHookParam.args[0], CLS_REQ_GET_OUTBOX_READ_DATE)) {
                                try {
                                    Object req = methodHookParam.args[0];
                                    Object reqPeer = gf(req, "peer");
                                    long reqDid = 0;
                                    if (isInst(reqPeer, CLS_INPUT_PEER_USER)) reqDid = gl(reqPeer, "user_id", 0L);
                                    else if (isInst(reqPeer, CLS_INPUT_PEER_CHAT)) reqDid = -gl(reqPeer, "chat_id", 0L);
                                    else if (isInst(reqPeer, CLS_INPUT_PEER_CHANNEL)) reqDid = -1000000000000L - gl(reqPeer, "channel_id", 0L);
                                    else if (isInst(reqPeer, CLS_INPUT_PEER_USER_FROM_MSG)) reqDid = gl(reqPeer, "user_id", 0L);
                                    else if (isInst(reqPeer, CLS_INPUT_PEER_CHANNEL_FROM_MSG)) reqDid = -1000000000000L - gl(reqPeer, "channel_id", 0L);
                                    final long targetDid = reqDid;
                                    final int targetMid = gi(req, "msg_id", 0);
                                    final Object origDelegate = methodHookParam.args.length > 1 ? methodHookParam.args[1] : null;
                                    Method origRunTmp = null;
                                    if (origDelegate != null) {
                                        for (Method om : origDelegate.getClass().getMethods()) {
                                            if ("run".equals(om.getName()) && om.getParameterTypes().length == 2) {
                                                origRunTmp = om;
                                                break;
                                            }
                                        }
                                        if (origRunTmp != null) origRunTmp.setAccessible(true);
                                    }
                                    final Method origRun = origRunTmp;
                                    methodHookParam.args[1] = makeReqDelegate(new RespCb() {
                                        @Override
                                        public void run(Object response, Object error) {
                                            if (isInst(response, CLS_OUTBOX_READ_DATE)) {
                                                int date = gi(response, "date", 0);
                                                if (date > 0 && targetDid != 0 && targetMid > 0) {
                                                    Main.saveReadDate(targetDid, targetMid, date);
                                                }
                                                if (origDelegate != null && origRun != null) {
                                                    try { origRun.invoke(origDelegate, response, error); } catch (Throwable ignored) {}
                                                }
                                            } else {
                                                int savedDate = Main.getReadDate(targetDid, targetMid);
                                                if (savedDate > 0) {
                                                    Object fallback = newInst(CLS_OUTBOX_READ_DATE);
                                                    sf(fallback, "date", Integer.valueOf(savedDate));
                                                    if (origDelegate != null && origRun != null) {
                                                        try { origRun.invoke(origDelegate, fallback, null); } catch (Throwable ignored) {}
                                                    }
                                                } else if (origDelegate != null && origRun != null) {
                                                    try { origRun.invoke(origDelegate, response, error); } catch (Throwable ignored) {}
                                                }
                                            }
                                        }
                                    });
                                } catch (Throwable ignored) {}
                            }

                        } catch (Throwable th) {

                        }

                    }

                });

            } catch (Exception e) {

                Main.err("hkSR", e);

            }

        }

        private void hkUpdates() {

            Method method;

            try {

                Method[] declaredMethods = MessagesController.class.getDeclaredMethods();

                int length = declaredMethods.length;

                int i = 0;

                while (true) {

                    if (i >= length) {

                        method = null;

                        break;

                    }

                    method = declaredMethods[i];

                    if ("processUpdates".equals(method.getName()) && method.getParameterTypes().length == 2 && method.getParameterTypes()[1] == Boolean.TYPE) {

                        break;

                    }

                    i++;

                }

                if (method == null) {

                    return;

                }

                final Class<?> cShortMsg = Main.resolveClass("org.telegram.tlgen.TLGen_Updates_updateShortMessage", "org.telegram.tgnet.TLRPC$TL_updateShortMessage");
                final Class<?> cShortChatMsg = Main.resolveClass("org.telegram.tlgen.TLGen_Updates_updateShortChatMessage", "org.telegram.tgnet.TLRPC$TL_updateShortChatMessage");
                final Class<?> cReadOutbox = Main.resolveClass("org.telegram.tlgen.TLGen_Update_updateReadHistoryOutbox", "org.telegram.tgnet.tl.TL_update$TL_updateReadHistoryOutbox", "org.telegram.tgnet.TLRPC$TL_updateReadHistoryOutbox");
                final Class<?> cReadChanOutbox = Main.resolveClass("org.telegram.tlgen.TLGen_Update_updateReadChannelOutbox", "org.telegram.tgnet.tl.TL_update$TL_updateReadChannelOutbox", "org.telegram.tgnet.TLRPC$TL_updateReadChannelOutbox");
                final Class<?> cUserStatus = Main.resolveClass("org.telegram.tlgen.TLGen_Update_updateUserStatus", "org.telegram.tgnet.tl.TL_update$TL_updateUserStatus", "org.telegram.tgnet.TLRPC$TL_updateUserStatus");
                final Class<?> cUserTyping = Main.resolveClass("org.telegram.tlgen.TLGen_Update_updateUserTyping", "org.telegram.tgnet.tl.TL_update$TL_updateUserTyping", "org.telegram.tgnet.TLRPC$TL_updateUserTyping");
                final Class<?> cChatTyping = Main.resolveClass("org.telegram.tlgen.TLGen_Update_updateChatUserTyping", "org.telegram.tgnet.tl.TL_update$TL_updateChatUserTyping", "org.telegram.tgnet.TLRPC$TL_updateChatUserTyping");
                final Class<?> cChanTyping = Main.resolveClass("org.telegram.tlgen.TLGen_Update_updateChannelUserTyping", "org.telegram.tgnet.tl.TL_update$TL_updateChannelUserTyping", "org.telegram.tgnet.TLRPC$TL_updateChannelUserTyping");
                final Class<?> cEditMsg = Main.CLS_EDIT_MSG;
                final Class<?> cEditChanMsg = Main.CLS_EDIT_CHAN_MSG;
                final Class<?> cBotReact = Main.resolveClass("org.telegram.tgnet.tl.TL_update$TL_updateBotMessageReaction", "org.telegram.tgnet.TLRPC$TL_updateBotMessageReaction");
                final Class<?> cMsgReact = Main.resolveClass("org.telegram.tlgen.TLGen_Update_updateMessageReactions", "org.telegram.tgnet.tl.TL_update$TL_updateMessageReactions", "org.telegram.tgnet.TLRPC$TL_updateMessageReactions");
                final Class<?> cNewMsg = Main.resolveClass("org.telegram.tlgen.TLGen_Update_updateNewMessage", "org.telegram.tgnet.tl.TL_update$TL_updateNewMessage", "org.telegram.tgnet.TLRPC$TL_updateNewMessage");
                final Class<?> cNewChanMsg = Main.resolveClass("org.telegram.tlgen.TLGen_Update_updateNewChannelMessage", "org.telegram.tgnet.tl.TL_update$TL_updateNewChannelMessage", "org.telegram.tgnet.TLRPC$TL_updateNewChannelMessage");
                final Class<?> cStOnline = Main.CLS_STATUS_ONLINE;
                final Class<?> cStOffline = Main.CLS_STATUS_OFFLINE;

                this.hooks.add(XposedBridge.hookMethod(method, new XC_MethodHook() {

                    public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {

                        if (Main.cfg.b("save_edits", true)) {

                            Main.processEditsInUpdates(methodHookParam.thisObject, methodHookParam.args[0]);

                        }

                    }

                    public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {

                        // Запись последнего онлайна: при включённом трекере присутствия

                        // ИЛИ "Сохранять последний онлайн" фиксируем время, когда

                        // пользователь был замечен в сети (статус, печатает, новые

                        // сообщения, короткие апдейты).

                        boolean track = Main.cfg.b("presence_track", false);

                        boolean saveLast = Main.cfg.b("save_last_online", false);

                        if (!track && !saveLast) {

                            return;

                        }

                        try {

                            Object arg = methodHookParam.args[0];

                            if (arg == null) {

                                return;

                            }

                            long now = -1L;

                            Class<?> ac = arg.getClass();

                            if (ac == cShortMsg) {
                                try {
                                    if (!Boolean.TRUE.equals(Main.gf(arg, "out"))) {
                                        now = ConnectionsManager.getInstance(UserConfig.selectedAccount).getCurrentTime();
                                        long uid = ((Number) Main.gf(arg, "user_id")).longValue();
                                        int date = ((Number) Main.gf(arg, "date")).intValue();
                                        Main.presenceRecord(uid, date > 0 ? date : now);
                                    }
                                } catch (Exception e) {
                                }
                            } else if (ac == cShortChatMsg) {
                                try {
                                    if (!Boolean.TRUE.equals(Main.gf(arg, "out"))) {
                                        now = ConnectionsManager.getInstance(UserConfig.selectedAccount).getCurrentTime();
                                        long uid = ((Number) Main.gf(arg, "from_id")).longValue();
                                        int date = ((Number) Main.gf(arg, "date")).intValue();
                                        Main.presenceRecord(uid, date > 0 ? date : now);
                                    }
                                } catch (Exception e) {
                                }
                            } else if (ac == cReadOutbox) {
                                try {
                                    now = ConnectionsManager.getInstance(UserConfig.selectedAccount).getCurrentTime();
                                    Object peer = Main.gf(arg, "peer");
                                    long did = peer != null ? (gl(peer, "user_id", 0L) != 0 ? gl(peer, "user_id", 0L) : (gl(peer, "chat_id", 0L) != 0 ? -gl(peer, "chat_id", 0L) : -1000000000000L - gl(peer, "channel_id", 0L))) : 0;
                                    int maxId = ((Number) Main.gf(arg, "max_id")).intValue();
                                    if (did > 0) {
                                        Main.presenceRecord(did, now);
                                    }
                                    if (did != 0 && maxId > 0) {
                                        Main.saveReadDate(did, maxId, (int) now);
                                    }
                                } catch (Exception e) {}
                            } else if (ac == cReadChanOutbox) {
                                try {
                                    now = ConnectionsManager.getInstance(UserConfig.selectedAccount).getCurrentTime();
                                    long channelId = ((Number) Main.gf(arg, "channel_id")).longValue();
                                    int maxId = ((Number) Main.gf(arg, "max_id")).intValue();
                                    if (channelId != 0 && maxId > 0) {
                                        Main.saveReadDate(-1000000000000L - channelId, maxId, (int) now);
                                    }
                                } catch (Exception e) {}
                            }

                            Object updates = Main.gf(arg, "updates");

                            if (updates instanceof ArrayList) {

                                ArrayList arr = (ArrayList) updates;
                                int sz = arr.size();
                                if (sz == 0) {
                                    return;
                                }
                                if (now < 0) {
                                    now = ConnectionsManager.getInstance(UserConfig.selectedAccount).getCurrentTime();
                                }
                                int startIdx = sz > 200 ? sz - 100 : 0;

                                for (int idx = startIdx; idx < sz; idx++) {

                                    Object next = arr.get(idx);
                                    if (next == null) continue;

                                    Class<?> nc = next.getClass();

                                    if (nc == cUserStatus) {

                                        try {

                                            long uid = ((Number) Main.gf(next, "user_id")).longValue();

                                            Object st = Main.gf(next, "status");

                                            if (st == null) {

                                                continue;

                                            }

                                            Class<?> sc = st.getClass();

                                            if (sc == cStOnline) {

                                                Main.presenceRecord(uid, now);

                                            } else if (sc == cStOffline) {

                                                long wasOnline = 0;

                                                try {

                                                    Object w = Main.gf(st, "was_online");

                                                    if (w instanceof Number) {

                                                        wasOnline = ((Number) w).longValue();

                                                    }

                                                } catch (Exception e) {

                                                }

                                                long expires = 0;

                                                try {

                                                    Object ex = Main.gf(st, "expires");

                                                    if (ex instanceof Number) {

                                                        expires = ((Number) ex).longValue();

                                                    }

                                                } catch (Exception e2) {

                                                }

                                                if (wasOnline <= 0) {

                                                    wasOnline = expires;

                                                }

                                                if (wasOnline > now) {

                                                    wasOnline = now;

                                                }

                                                Main.presenceRecord(uid, wasOnline);

                                            }

                                        } catch (Exception e3) {

                                        }

                                    } else if (nc == cUserTyping) {

                                        try {

                                            Main.presenceRecord(((Number) Main.gf(next, "user_id")).longValue(), now);

                                        } catch (Exception e4) {

                                        }

                                    } else if (nc == cChatTyping || nc == cChanTyping) {

                                        try {

                                            Object fromId = Main.gf(next, "from_id");

                                            if (isInst(fromId, CLS_PEER)) {

                                                Main.presenceRecord(gl(fromId, "user_id", 0L), now);

                                            }

                                        } catch (Exception e5) {

                                        }

                                    } else if (nc == cReadOutbox) {
                                        try {
                                            Object peer = Main.gf(next, "peer");
                                            long did = peer != null ? (gl(peer, "user_id", 0L) != 0 ? gl(peer, "user_id", 0L) : (gl(peer, "chat_id", 0L) != 0 ? -gl(peer, "chat_id", 0L) : -1000000000000L - gl(peer, "channel_id", 0L))) : 0;
                                            int maxId = ((Number) Main.gf(next, "max_id")).intValue();
                                            if (did > 0) {
                                                Main.presenceRecord(did, now);
                                            }
                                            if (did != 0 && maxId > 0) {
                                                Main.saveReadDate(did, maxId, (int) now);
                                            }
                                        } catch (Exception e) {}
                                    } else if (nc == cReadChanOutbox) {
                                        try {
                                            long channelId = ((Number) Main.gf(next, "channel_id")).longValue();
                                            int maxId = ((Number) Main.gf(next, "max_id")).intValue();
                                            if (channelId != 0 && maxId > 0) {
                                                Main.saveReadDate(-1000000000000L - channelId, maxId, (int) now);
                                            }
                                        } catch (Exception e) {}
                                    } else if (nc == cEditMsg || nc == cEditChanMsg) {
                                        try {
                                            Object msg = Main.gf(next, "message");
                                            if (isInst(msg, CLS_MESSAGE)) {
                                                if (!gb(msg, "out", false)) {
                                                    long uid = 0;
                                                    Object mFrom = gf(msg, "from_id");
                                                    Object mPeer = gf(msg, "peer_id");
                                                    if (isInst(mFrom, CLS_PEER_USER)) {
                                                        uid = gl(mFrom, "user_id", 0L);
                                                    } else if (isInst(mPeer, CLS_PEER_USER)) {
                                                        uid = gl(mPeer, "user_id", 0L);
                                                    }
                                                    if (uid > 0) {
                                                        int ed = gi(msg, "edit_date", 0);
                                                        int dt = gi(msg, "date", 0);
                                                        Main.presenceRecord(uid, ed > 0 ? ed : (dt > 0 ? dt : now));
                                                    }
                                                }
                                            }
                                        } catch (Exception e) {}
                                    } else if (nc == cBotReact) {
                                        try {
                                            Object peer = Main.gf(next, "peer");
                                            long uid = 0;
                                            Object actor = Main.gf(next, "actor");
                                            if (isInst(actor, CLS_PEER)) {
                                                uid = gl(actor, "user_id", 0L);
                                            } else if (peer != null && gl(peer, "user_id", 0L) > 0) {
                                                uid = gl(peer, "user_id", 0L);
                                            }
                                            int date = ((Number) Main.gf(next, "date")).intValue();
                                            if (uid > 0) {
                                                Main.presenceRecord(uid, date > 0 ? date : now);
                                            }
                                        } catch (Exception e) {}
                                    } else if (nc == cMsgReact) {
                                        try {
                                            Object reactions = Main.gf(next, "reactions");
                                            Object recent = reactions != null ? Main.gf(reactions, "recent_reactions") : null;
                                            if (recent instanceof ArrayList) {
                                                for (Object r : (ArrayList) recent) {
                                                    if (r == null) continue;
                                                    Object rp = Main.gf(r, "peer_id");
                                                    if (isInst(rp, CLS_PEER_USER) && gl(rp, "user_id", 0L) > 0) {
                                                        int rDate = 0;
                                                        try { rDate = ((Number) Main.gf(r, "date")).intValue(); } catch (Exception ignored) {}
                                                        if (rDate > 0) {
                                                            Main.presenceRecord(gl(rp, "user_id", 0L), rDate);
                                                        }
                                                    }
                                                }
                                            }
                                        } catch (Exception e) {}
                                    } else if (nc == cNewMsg || nc == cNewChanMsg) {

                                        try {

                                            Object msg = Main.gf(next, "message");

                                            if (isInst(msg, CLS_MESSAGE)) {

                                                boolean out = gb(msg, "out", false);

                                                if (!out) {
                                                    long uid = 0;
                                                    Object mFrom = gf(msg, "from_id");
                                                    Object mPeer = gf(msg, "peer_id");
                                                    if (isInst(mFrom, CLS_PEER_USER) && gl(mFrom, "user_id", 0L) > 0) {
                                                        uid = gl(mFrom, "user_id", 0L);
                                                    } else if (isInst(mPeer, CLS_PEER_USER) && gl(mPeer, "user_id", 0L) > 0) {
                                                        uid = gl(mPeer, "user_id", 0L);
                                                    }
                                                    if (uid > 0) {
                                                        int mDt = gi(msg, "date", 0);
                                                        Main.presenceRecord(uid, mDt > 0 ? mDt : now);
                                                    }
                                                }

                                            }

                                        } catch (Exception e7) {

                                        }

                                    }

                                }

                            }

                        } catch (Exception e8) {

                        }

                    }

                }));

            } catch (Exception e) {

                Main.err("hkUpd", e);

            }

        }

        // ============ re:extera DeletionBypass & capture engine ============

        public static final class DeletionBypass {

            private static final long TTL_MS = 60000L;

            private static final long PURGE_TTL_MS = 5000L;

            private static final ConcurrentHashMap<String, Long> storage = new ConcurrentHashMap<>();

            private static final ConcurrentHashMap<String, Long> ui = new ConcurrentHashMap<>();

            private static final ConcurrentHashMap<String, Long> purgeBypass = new ConcurrentHashMap<>();

            private static String key(long did, int mid) {

                return did + ":" + mid;

            }

            private static long altDialogId(long did) {
                if (did < -1000000000000L) return -(-did - 1000000000000L);
                if (did < 0) return -1000000000000L - (-did);
                return 0L;
            }

            public static void allowPurge(long dialogId, Collection<Integer> messageIds) {
                if (messageIds == null || messageIds.isEmpty()) return;
                long exp = SystemClock.elapsedRealtime() + PURGE_TTL_MS;
                long alt = altDialogId(dialogId);
                for (Integer mid : messageIds) {
                    if (mid == null) continue;
                    int m = mid.intValue();
                    purgeBypass.put(key(dialogId, m), exp);
                    if (alt != 0L) purgeBypass.put(key(alt, m), exp);
                }
            }

            private static boolean isPurgeBypassed(long dialogId, int messageId) {
                long now = SystemClock.elapsedRealtime();
                Long exp = purgeBypass.get(key(dialogId, messageId));
                if (exp != null) {
                    if (now <= exp.longValue()) return true;
                    purgeBypass.remove(key(dialogId, messageId));
                }
                long alt = altDialogId(dialogId);
                if (alt != 0L) {
                    Long exp2 = purgeBypass.get(key(alt, messageId));
                    if (exp2 != null) {
                        if (now <= exp2.longValue()) return true;
                        purgeBypass.remove(key(alt, messageId));
                    }
                }
                return false;
            }

            public static void allow(long dialogId, Collection<Integer> messageIds) {

                if (messageIds == null || messageIds.isEmpty()) return;

                long exp = SystemClock.elapsedRealtime() + TTL_MS;

                evictExpired();

                for (Integer mid : messageIds) {

                    if (mid == null) continue;

                    String k = key(dialogId, mid.intValue());

                    storage.put(k, exp);

                    ui.put(k, exp);

                }

            }

            public static boolean consumeStorage(long dialogId, int messageId) {

                if (isPurgeBypassed(dialogId, messageId)) return true;

                return consume(storage, key(dialogId, messageId));

            }

            public static boolean consumeUi(long dialogId, int messageId) {

                if (isPurgeBypassed(dialogId, messageId)) return true;

                return consume(ui, key(dialogId, messageId));

            }

            public static boolean peekUi(long dialogId, int messageId) {

                if (isPurgeBypassed(dialogId, messageId)) return true;

                Long exp = ui.get(key(dialogId, messageId));

                return exp != null && exp.longValue() >= SystemClock.elapsedRealtime();

            }

            private static boolean consume(ConcurrentHashMap<String, Long> map, String k) {

                Long exp = map.remove(k);

                return exp != null && exp.longValue() >= SystemClock.elapsedRealtime();

            }

            private static void evictExpired() {

                long now = SystemClock.elapsedRealtime();

                storage.entrySet().removeIf(e -> e.getValue() < now);

                ui.entrySet().removeIf(e -> e.getValue() < now);

            }

        }

        private static final ThreadLocal<Boolean> rangeDeleteActive = ThreadLocal.withInitial(() -> Boolean.FALSE);

        public static Map<Long, List<Integer>> resolveDialogsForMids(MessagesStorage storage, int currentAccount, Collection<Integer> messageIds) {
            if (messageIds == null || messageIds.isEmpty()) {
                return Collections.emptyMap();
            }
            Map<Long, List<Integer>> messagesByDialog = new HashMap<>();
            org.telegram.SQLite.SQLiteDatabase db = null;
            try {
                if (storage != null) {
                    db = storage.getDatabase();
                } else {
                    db = MessagesStorage.getInstance(currentAccount).getDatabase();
                }
            } catch (Throwable t) {}

            List<Integer> unresolvedIds = new ArrayList<>(messageIds);
            if (db != null) {
                try {
                    ArrayList<Integer> validQueryIds = new ArrayList<>(messageIds.size());
                    for (Integer mid : messageIds) {
                        if (mid != null && mid.intValue() > 0) {
                            validQueryIds.add(mid);
                        }
                    }
                    final int CHUNK = 400;
                    for (int offset = 0; offset < validQueryIds.size(); offset += CHUNK) {
                        int end = Math.min(offset + CHUNK, validQueryIds.size());
                        StringBuilder sb = new StringBuilder();
                        for (int i = offset; i < end; i++) {
                            if (i > offset) sb.append(",");
                            sb.append(validQueryIds.get(i).intValue());
                        }
                        org.telegram.SQLite.SQLiteCursor cursor = db.queryFinalized("SELECT uid, mid FROM messages_v2 WHERE mid IN (" + sb.toString() + ") AND is_channel = 0");
                        while (cursor.next()) {
                            long msgUid = cursor.longValue(0);
                            int msgMid = cursor.intValue(1);
                            if (msgUid == 489000L) continue;
                            unresolvedIds.remove(Integer.valueOf(msgMid));
                            List<Integer> list = messagesByDialog.get(msgUid);
                            if (list == null) {
                                list = new ArrayList<>();
                                messagesByDialog.put(msgUid, list);
                            }
                            list.add(msgMid);
                        }
                        cursor.dispose();
                    }
                } catch (Throwable t) {
                    Main.err("resolveDialogsDb", new Exception(t));
                }
            }

            if (!unresolvedIds.isEmpty()) {
                try {
                    BaseFragment lastFrag = LaunchActivity.getLastFragment();
                    if (lastFrag instanceof ChatActivity) {
                        ChatActivity ca = (ChatActivity) lastFrag;
                        long caDid = ca.getDialogId();
                        Object caChat = getCurrentChatCompat(ca);
                        boolean isChan = caChat != null && chatIsChannel(caChat);
                        if (caDid != 0 && caDid != 489000L && !isChan && ca.messages != null) {
                            HashSet<Integer> unresolvedSet = new HashSet<>(unresolvedIds);
                            for (MessageObject mo : ca.messages) {
                                if (mo == null) continue;
                                int mid = mo.getId();
                                if (mid > 0 && unresolvedSet.remove(Integer.valueOf(mid))) {
                                    unresolvedIds.remove(Integer.valueOf(mid));
                                    List<Integer> list = messagesByDialog.get(caDid);
                                    if (list == null) {
                                        list = new ArrayList<>();
                                        messagesByDialog.put(caDid, list);
                                    }
                                    list.add(Integer.valueOf(mid));
                                }
                            }
                        }
                    }
                } catch (Throwable ignored) {}
            }

            if (!unresolvedIds.isEmpty()) {
                try {
                    MessagesController mc = MessagesController.getInstance(currentAccount);
                    for (Integer mid : unresolvedIds) {
                        if (mid == null || mid.intValue() <= 0) continue;
                        long foundDid = 0;
                        try {
                            Object dialogMessagesByIds = Main.gf(mc, "dialogMessagesByIds");
                            if (dialogMessagesByIds != null) {
                                Object obj = Main.mapGet(dialogMessagesByIds, mid.intValue());
                                if (obj instanceof MessageObject) {
                                    foundDid = ((MessageObject) obj).getDialogId();
                                }
                            }
                        } catch (Throwable ignored) {}
                        if (foundDid != 0 && foundDid != 489000L && foundDid > -1000000000000L) {
                            boolean isChan = false;
                            if (foundDid < 0) {
                                try {
                                    Object ch = getChatCompat(mc, -foundDid);
                                    if (ch != null && chatIsChannel(ch)) isChan = true;
                                } catch (Throwable ignored) {}
                            }
                            if (!isChan) {
                                List<Integer> list = messagesByDialog.get(foundDid);
                                if (list == null) {
                                    list = new ArrayList<>();
                                    messagesByDialog.put(foundDid, list);
                                }
                                list.add(mid);
                            }
                        }
                    }
                } catch (Throwable ignored) {}
            }
            return messagesByDialog;
        }

        private Map<Integer, String> collectDeletedTexts(long did, List<Integer> mids) {

            HashMap<Integer, String> out = new HashMap<>();

            if (mids == null || mids.isEmpty()) return out;

            try {

                Object dialogMessagesByIds = Main.gf(MessagesController.getInstance(UserConfig.selectedAccount), "dialogMessagesByIds");

                if (dialogMessagesByIds != null) {

                    for (Integer mid : mids) {

                        Object mo = Main.mapGet(dialogMessagesByIds, mid.intValue());

                        if (mo instanceof MessageObject) {

                            out.put(mid, Main.encodeData(extractText((MessageObject) mo), (MessageObject) mo));

                        }

                    }

                }

            } catch (Exception ignored) {}

            if (out.size() < mids.size()) {

                try {

                    BaseFragment lastFragment = LaunchActivity.getLastFragment();

                    if (lastFragment instanceof ChatActivity) {

                        ChatActivity chatActivity = (ChatActivity) lastFragment;

                        Field messagesField = ChatActivity.class.getDeclaredField("messages");

                        messagesField.setAccessible(true);

                        ArrayList messages = (ArrayList) messagesField.get(chatActivity);

                        if (messages != null) {

                            HashSet<Integer> remaining = new HashSet<>(mids);

                            remaining.removeAll(out.keySet());

                            for (Object next : messages) {

                                if (remaining.isEmpty()) break;

                                if (next instanceof MessageObject) {

                                    MessageObject mo = (MessageObject) next;

                                    if (remaining.remove(Integer.valueOf(mo.getId()))) {

                                        out.put(Integer.valueOf(mo.getId()), Main.encodeData(extractText(mo), mo));

                                    }

                                }

                            }

                        }

                    }

                } catch (Exception ignored) {}

            }

            return out;

        }

        private void saveDeletedBatch(long did, List<Integer> mids) {

            if (did == 0 || did == 489000L || mids == null || mids.isEmpty() || Main.db == null) {

                return;

            }

            ArrayList<Integer> filteredMids = new ArrayList<>();

            for (Integer midObj : mids) {

                if (midObj == null) continue;

                int mid = midObj.intValue();

                if (mid <= 0) continue;

                filteredMids.add(midObj);

            }

            if (filteredMids.isEmpty()) {

                return;

            }

            Map<Integer, String> texts = collectDeletedTexts(did, filteredMids);

            HashMap<Integer, String> withFallback = new HashMap<>();

            HashMap<Long, MessageObject> objects = new HashMap<>();

            Object dialogMessagesByIds = Main.gf(MessagesController.getInstance(UserConfig.selectedAccount), "dialogMessagesByIds");

            for (Integer mid : filteredMids) {

                String text = texts.get(mid);

                withFallback.put(mid, (text == null || text.isEmpty()) ? "✉" : text);

                Object found = dialogMessagesByIds != null ? Main.mapGet(dialogMessagesByIds, mid.intValue()) : null;

                if (found instanceof MessageObject && ((MessageObject) found).getDialogId() == did) {

                    objects.put(Long.valueOf(mid.longValue()), (MessageObject) found);

                }

            }

            Main.db.markRem(did, filteredMids, withFallback);

            Main.saveAttachments(did, new ArrayList<>(filteredMids), objects);

            Main.refreshCellsForMids(new ArrayList<>(filteredMids));

        }

        private void hkMarkDel() {
            try {
                for (final Method method : MessagesStorage.class.getDeclaredMethods()) {
                    String name = method.getName();
                    Class<?>[] pTypes = method.getParameterTypes();
                    if ("markMessagesAsDeleted".equals(name) || "markMessagesAsDeletedInternal".equals(name)) {
                        if (pTypes.length >= 2 && pTypes[0] == Long.TYPE && pTypes[1] == ArrayList.class) {
                            final int reasonIdx = ("markMessagesAsDeletedInternal".equals(name) && pTypes.length >= 4 && pTypes[3] == Integer.TYPE) ? 3
                                    : (("markMessagesAsDeleted".equals(name) && pTypes.length >= 5 && pTypes[4] == Integer.TYPE) ? 4 : -1);
                            try {
                                method.setAccessible(true);
                                this.hooks.add(XposedBridge.hookMethod(method, new XC_MethodHook() {
                                    @Override
                                    public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
                                        try {
                                            if (!Main.cfg.b("save_deleted", true) || Main.db == null) return;
                                            if (rangeDeleteActive.get()) return;
                                            if (reasonIdx >= 0 && ((Number) methodHookParam.args[reasonIdx]).intValue() != 0) return;
                                            long did = ((Number) methodHookParam.args[0]).longValue();
                                            if (did == 489000L || Main.purgeDialogs.contains(Long.valueOf(did))) return;
                                            if (did != 0 && !Main.cfg.b("save_bot_chats", false) && Main.isBotDialog(did)) return;

                                            ArrayList<Integer> original = (ArrayList<Integer>) methodHookParam.args[1];
                                            if (original == null || original.isEmpty()) return;

                                            ArrayList<Integer> validIds = new ArrayList<>();
                                            ArrayList<Integer> tempIds = new ArrayList<>();
                                            for (Integer id : original) {
                                                if (id == null) continue;
                                                int v = id.intValue();
                                                if (v > 0 && !DeletionBypass.consumeStorage(did, v)) {
                                                    validIds.add(id);
                                                } else {
                                                    tempIds.add(id);
                                                }
                                            }

                                            methodHookParam.args[1] = tempIds;
                                            Log.i(TAG, "[DEL] hkMD did=" + did + " valid=" + validIds.size() + " temp=" + tempIds.size() + " orig=" + original.size() + " first=" + (original.isEmpty() ? 0 : original.get(0)) + " last=" + (original.isEmpty() ? 0 : original.get(original.size() - 1)));
                                            if (tempIds.isEmpty()) {
                                                if (methodHookParam.method instanceof Method && ArrayList.class.isAssignableFrom(((Method) methodHookParam.method).getReturnType())) {
                                                    methodHookParam.setResult(new ArrayList<Long>());
                                                } else {
                                                    methodHookParam.setResult(null);
                                                }
                                            }

                                            if (!validIds.isEmpty()) {
                                                int currentAccount = Main.resolveAccount(methodHookParam.thisObject);
                                                Map<Long, List<Integer>> messagesByDialog = new HashMap<>();
                                                if (did != 0) {
                                                    messagesByDialog.put(did, validIds);
                                                } else {
                                                    MessagesStorage storage = (MessagesStorage) methodHookParam.thisObject;
                                                    messagesByDialog.putAll(resolveDialogsForMids(storage, currentAccount, validIds));
                                                }

                                                for (Map.Entry<Long, List<Integer>> entry : messagesByDialog.entrySet()) {
                                                    long targetDid = entry.getKey().longValue();
                                                    List<Integer> targetIds = entry.getValue();
                                                    if (targetDid == 0 || targetDid == 489000L) continue;
                                                    if (!Main.cfg.b("save_bot_chats", false) && Main.isBotDialog(targetDid)) continue;
                                                    Main.addDeleted(targetDid, targetIds);
                                                    saveDeletedBatch(targetDid, targetIds);
                                                    Main.forceUpdateViews(currentAccount, targetDid, targetIds);
                                                }
                                            }
                                        } catch (Throwable t) {
                                            Main.err("hkMD", new Exception(t));
                                        }
                                    }
                                }));
                            } catch (Throwable ignored) {}
                        } else if (pTypes.length >= 2 && pTypes[0] == Long.TYPE && pTypes[1] == Integer.TYPE) {
                            try {
                                method.setAccessible(true);
                                this.hooks.add(XposedBridge.hookMethod(method, new XC_MethodHook() {
                                    @Override
                                    public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
                                        try {
                                            if (!Main.cfg.b("save_deleted", true) || Main.db == null) return;
                                            if (rangeDeleteActive.get()) return;
                                            long rawId = ((Number) methodHookParam.args[0]).longValue();
                                            int maxMid = ((Number) methodHookParam.args[1]).intValue();
                                            long did = rawId > 0L ? -rawId : rawId;
                                            if (did == 0L || did == 489000L || Main.purgeDialogs.contains(Long.valueOf(did)) || Main.purgeDialogs.contains(Long.valueOf(rawId))) return;
                                            if (!Main.cfg.b("save_bot_chats", false) && Main.isBotDialog(did)) return;

                                            if (maxMid > 0 && !DeletionBypass.consumeStorage(did, maxMid)) {
                                                if (methodHookParam.method instanceof Method && ArrayList.class.isAssignableFrom(((Method) methodHookParam.method).getReturnType())) {
                                                    methodHookParam.setResult(new ArrayList<Long>());
                                                } else {
                                                    methodHookParam.setResult(null);
                                                }
                                                int currentAccount = Main.resolveAccount(methodHookParam.thisObject);
                                                ArrayList<Integer> targetIds = new ArrayList<>();
                                                try {
                                                    MessagesStorage storage = (MessagesStorage) methodHookParam.thisObject;
                                                    org.telegram.SQLite.SQLiteDatabase sdb = storage != null ? storage.getDatabase() : null;
                                                    if (sdb != null) {
                                                        org.telegram.SQLite.SQLiteCursor cursor = sdb.queryFinalized(
                                                                String.format(Locale.US, "SELECT mid FROM messages_v2 WHERE uid = %d AND mid <= %d AND mid > 0", did, maxMid)
                                                        );
                                                        while (cursor.next()) {
                                                            int m = cursor.intValue(0);
                                                            if (m > 0 && !DeletionBypass.consumeStorage(did, m)) {
                                                                targetIds.add(Integer.valueOf(m));
                                                            }
                                                        }
                                                        cursor.dispose();
                                                    }
                                                } catch (Throwable ignored) {}
                                                if (!targetIds.contains(Integer.valueOf(maxMid))) {
                                                    targetIds.add(Integer.valueOf(maxMid));
                                                }
                                                Main.addDeleted(did, targetIds);
                                                saveDeletedBatch(did, targetIds);
                                                Main.forceUpdateViews(currentAccount, did, targetIds);
                                            }
                                        } catch (Throwable t) {
                                            Main.err("hkMD_single", new Exception(t));
                                        }
                                    }
                                }));
                            } catch (Throwable ignored) {}
                        }
                    } else if ("updateDialogsWithDeletedMessages".equals(name) || "updateDialogsWithDeletedMessagesInternal".equals(name)) {
                        if (pTypes.length >= 3 && pTypes[0] == Long.TYPE && pTypes[1] == Long.TYPE && pTypes[2] == ArrayList.class) {
                            final boolean isInternal = name.endsWith("Internal");
                            try {
                                method.setAccessible(true);
                                this.hooks.add(XposedBridge.hookMethod(method, new XC_MethodHook() {
                                    @Override
                                    public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
                                        try {
                                            if (!Main.cfg.b("save_deleted", true) || Main.db == null) return;
                                            if (rangeDeleteActive.get()) return;
                                            long uid = ((Number) methodHookParam.args[0]).longValue();
                                            long channelId = ((Number) methodHookParam.args[1]).longValue();
                                            long did = channelId != 0 ? -channelId : uid;
                                            if (did == 489000L || Main.purgeDialogs.contains(Long.valueOf(did))) return;
                                            if (did != 0 && !Main.cfg.b("save_bot_chats", false) && Main.isBotDialog(did)) return;

                                            ArrayList<Integer> original = (ArrayList<Integer>) methodHookParam.args[2];
                                            if (original == null || original.isEmpty()) return;

                                            ArrayList<Integer> validIds = new ArrayList<>();
                                            ArrayList<Integer> tempIds = new ArrayList<>();
                                            for (Integer id : original) {
                                                if (id == null) continue;
                                                int v = id.intValue();
                                                if (v > 0 && !DeletionBypass.consumeStorage(did, v)) {
                                                    validIds.add(id);
                                                } else {
                                                    tempIds.add(id);
                                                }
                                            }

                                            methodHookParam.args[2] = tempIds;
                                            Log.i(TAG, "[DEL] hkUD did=" + did + " ch=" + channelId + " valid=" + validIds.size() + " temp=" + tempIds.size() + " orig=" + original.size());
                                            if (!validIds.isEmpty() && methodHookParam.args.length >= 4) {
                                                methodHookParam.args[3] = null;
                                            }
                                            if (tempIds.isEmpty()) {
                                                methodHookParam.setResult(null);
                                            }

                                            if (!validIds.isEmpty()) {
                                                int currentAccount = Main.resolveAccount(methodHookParam.thisObject);
                                                Map<Long, List<Integer>> messagesByDialog = new HashMap<>();
                                                if (did != 0) {
                                                    messagesByDialog.put(did, validIds);
                                                } else {
                                                    MessagesStorage storage = (MessagesStorage) methodHookParam.thisObject;
                                                    messagesByDialog.putAll(resolveDialogsForMids(storage, currentAccount, validIds));
                                                }

                                                for (Map.Entry<Long, List<Integer>> entry : messagesByDialog.entrySet()) {
                                                    long targetDid = entry.getKey().longValue();
                                                    List<Integer> targetIds = entry.getValue();
                                                    if (targetDid == 0 || targetDid == 489000L) continue;
                                                    if (!Main.cfg.b("save_bot_chats", false) && Main.isBotDialog(targetDid)) continue;
                                                    Main.addDeleted(targetDid, targetIds);
                                                    saveDeletedBatch(targetDid, targetIds);
                                                    Main.forceUpdateViews(currentAccount, targetDid, targetIds);
                                                }
                                            }
                                        } catch (Throwable t) {
                                            Main.err("hkUD", new Exception(t));
                                        }
                                    }
                                }));
                            } catch (Throwable ignored) {}
                        }
                    }
                }
            } catch (Exception e) {
                Main.err("hkMarkDel", e);
            }

            for (final Method method : MessagesController.class.getDeclaredMethods()) {
                if ("deleteMessagesRange".equals(method.getName())) {
                    try {
                        method.setAccessible(true);
                        this.hooks.add(XposedBridge.hookMethod(method, new XC_MethodHook() {
                            public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
                                rangeDeleteActive.set(Boolean.TRUE);
                            }

                            public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
                                rangeDeleteActive.remove();
                            }
                        }));
                    } catch (Exception e) {}
                } else if ("markDialogMessageAsDeleted".equals(method.getName())) {
                    Class<?>[] pts = method.getParameterTypes();
                    if (pts.length == 2 && pts[0] == Long.TYPE && pts[1] == ArrayList.class) {
                        try {
                            method.setAccessible(true);
                            this.hooks.add(XposedBridge.hookMethod(method, new XC_MethodHook() {
                                @Override
                                public void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                                    try {
                                        if (!Main.cfg.b("save_deleted", true) || Main.db == null) return;
                                        long did = ((Number) param.args[0]).longValue();
                                        if (did == 0L || did == 489000L || Main.purgeDialogs.contains(Long.valueOf(did))) return;
                                        if (!Main.cfg.b("save_bot_chats", false) && Main.isBotDialog(did)) return;
                                        ArrayList<Integer> orig = (ArrayList<Integer>) param.args[1];
                                        if (orig == null || orig.isEmpty()) return;
                                        ArrayList<Integer> allow = new ArrayList<>();
                                        ArrayList<Integer> protect = new ArrayList<>();
                                        for (Integer id : orig) {
                                            if (id == null) continue;
                                            int v = id.intValue();
                                            if (v > 0 && !DeletionBypass.peekUi(did, v)) {
                                                protect.add(id);
                                            } else {
                                                allow.add(id);
                                            }
                                        }
                                        if (!protect.isEmpty()) {
                                            Main.addDeleted(did, protect);
                                            saveDeletedBatch(did, protect);
                                        }
                                        param.args[1] = allow;
                                        if (allow.isEmpty()) {
                                            param.setResult(null);
                                        }
                                    } catch (Throwable ignored) {}
                                }
                            }));
                        } catch (Throwable ignored) {}
                    }
                }
            }
            try {
                Method mDelDlg = MessagesStorage.class.getDeclaredMethod("deleteDialog", Long.TYPE, Integer.TYPE);
                mDelDlg.setAccessible(true);
                this.hooks.add(XposedBridge.hookMethod(mDelDlg, new XC_MethodHook() {
                    @Override
                    public void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                        try {
                            if (!Main.cfg.b("save_deleted", true) || Main.db == null) return;
                            long did = ((Number) param.args[0]).longValue();
                            int messagesOnly = ((Number) param.args[1]).intValue();
                            if (messagesOnly == 3 && did != 0L && did != 489000L && !Main.purgeDialogs.contains(Long.valueOf(did)) && Main.hasDeletedForDialog(did)) {
                                Log.i(TAG, "[DEL] block deleteDialog(3) did=" + did);
                                param.setResult(null);
                            }
                        } catch (Throwable ignored) {}
                    }
                }));
            } catch (Throwable ignored) {}
        }

        private void hkProcDel() {
            try {
                this.hooks.add(XposedBridge.hookMethod(ChatActivity.class.getDeclaredMethod("processDeletedMessages", ArrayList.class, Long.TYPE, Boolean.TYPE, Boolean.TYPE), new XC_MethodHook() {
                    @Override
                    public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
                        try {
                            if (!Main.cfg.b("save_deleted", true) || Main.db == null) {
                                return;
                            }
                            final ChatActivity chatActivity = (ChatActivity) methodHookParam.thisObject;
                            if (chatActivity.getChatMode() != 0) {
                                return;
                            }
                            final long dialogId = chatActivity.getDialogId();
                            if (dialogId == 489000L || Main.purgeDialogs.contains(Long.valueOf(dialogId))) {
                                return;
                            }
                            if (dialogId != 0 && !Main.cfg.b("save_bot_chats", false) && Main.isBotDialog(dialogId)) {
                                return;
                            }
                            ArrayList<Integer> originalMessages = (ArrayList<Integer>) methodHookParam.args[0];
                            if (originalMessages == null || originalMessages.isEmpty()) {
                                return;
                            }

                            long argChannelId = ((Number) methodHookParam.args[1]).longValue();
                            Object currentChat = getCurrentChatCompat(chatActivity);
                            if (argChannelId != 0) {
                                boolean matchesChannel = (dialogId == -argChannelId || dialogId == -1000000000000L - argChannelId || (currentChat != null && gl(currentChat, "id", 0L) == argChannelId));
                                if (!matchesChannel) return;
                            } else {
                                if (currentChat != null && chatIsChannel(currentChat)) return;
                            }

                            HashSet<Integer> chatMids = null;
                            if (argChannelId == 0 && chatActivity.messages != null) {
                                chatMids = new HashSet<>();
                                for (MessageObject mo : chatActivity.messages) {
                                    if (mo != null && mo.getId() > 0) chatMids.add(Integer.valueOf(mo.getId()));
                                }
                            }
                            Object dmById = null;
                            ArrayList<MessageObject> dmList = null;
                            try {
                                MessagesController mc = MessagesController.getInstance(chatActivity.getCurrentAccount());
                                if (mc != null) {
                                    dmById = Main.gf(mc, "dialogMessagesByIds");
                                    if (mc.dialogMessage != null) {
                                        dmList = mc.dialogMessage.get(dialogId);
                                    }
                                }
                            } catch (Throwable ignored) {}

                            ArrayList<Integer> validIds = new ArrayList<>();
                            ArrayList<Integer> tempIds = new ArrayList<>();
                            for (Integer id : originalMessages) {
                                if (id == null) continue;
                                int v = id.intValue();
                                boolean belongsHere = (argChannelId != 0) || (chatMids != null && chatMids.contains(id)) || Main.isDeletedMsg(dialogId, v);
                                if (!belongsHere && dmById != null) {
                                    try {
                                        Object found = Main.mapGet(dmById, v);
                                        if (found instanceof MessageObject && ((MessageObject) found).getDialogId() == dialogId) {
                                            belongsHere = true;
                                        }
                                    } catch (Throwable ignored) {}
                                }
                                if (v > 0 && belongsHere && !DeletionBypass.consumeUi(dialogId, v)) {
                                    validIds.add(id);
                                } else {
                                    tempIds.add(id);
                                }
                            }

                            methodHookParam.args[0] = tempIds;
                            Log.i(TAG, "[DEL] hkPD did=" + dialogId + " ch=" + argChannelId + " valid=" + validIds.size() + " temp=" + tempIds.size() + " orig=" + originalMessages.size() + " last=" + (originalMessages.isEmpty() ? 0 : originalMessages.get(originalMessages.size() - 1)));
                            if (tempIds.isEmpty()) {
                                methodHookParam.setResult(null);
                            }

                            if (!validIds.isEmpty()) {
                                Main.addDeleted(dialogId, validIds);
                                saveDeletedBatch(dialogId, validIds);
                                HashSet<Integer> validSet = new HashSet<>(validIds);
                                try {
                                    if (chatActivity.messages != null) {
                                        for (MessageObject mo : chatActivity.messages) {
                                            if (mo != null && mo.deleted && validSet.contains(Integer.valueOf(mo.getId()))) {
                                                mo.deleted = false;
                                            }
                                        }
                                    }
                                } catch (Throwable ignored) {}
                                try {
                                    if (dmList != null) {
                                        for (MessageObject mo : dmList) {
                                            if (mo != null && mo.deleted && validSet.contains(Integer.valueOf(mo.getId()))) {
                                                mo.deleted = false;
                                            }
                                        }
                                    }
                                } catch (Throwable ignored) {}
                                Main.forceUpdateViews(chatActivity.getCurrentAccount(), dialogId, validIds);
                            }
                        } catch (Throwable t) {
                            Main.err("hkPD", new Exception(t));
                        }
                    }
                }));
            } catch (Exception e) {
                Main.err("hkProcDel", e);
            }
        }

        private void hkReplaceMsg() {
            try {
                Method mRep = ChatActivity.class.getDeclaredMethod("replaceMessageObjects", ArrayList.class, Integer.TYPE, Boolean.TYPE, Boolean.TYPE);
                mRep.setAccessible(true);
                this.hooks.add(XposedBridge.hookMethod(mRep, new XC_MethodHook() {
                    @Override
                    public void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                        try {
                            if (!Main.cfg.b("save_deleted", true) || Main.db == null) return;
                            ArrayList list = (ArrayList) param.args[0];
                            if (list == null || list.isEmpty()) return;
                            ChatActivity ca = (ChatActivity) param.thisObject;
                            if (ca.getChatMode() != 0) return;
                            long did = ca.getDialogId();
                            if (did == 0L || did == 489000L || Main.purgeDialogs.contains(Long.valueOf(did))) return;
                            if (!Main.cfg.b("save_bot_chats", false) && Main.isBotDialog(did)) return;

                            ArrayList keep = null;
                            ArrayList<Integer> blockedMids = null;
                            for (int i = 0, n = list.size(); i < n; i++) {
                                Object obj = list.get(i);
                                if (!(obj instanceof MessageObject)) {
                                    if (keep != null) keep.add(obj);
                                    continue;
                                }
                                MessageObject mo = (MessageObject) obj;
                                int mid = mo.getId();
                                Object moOwn = getMessageOwnerCompat(mo);
                                boolean isEmpty = mo.type < 0 || isInst(moOwn, CLS_MESSAGE_EMPTY);
                                boolean isClear = moOwn != null && isInst(gf(moOwn, "action"), CLS_ACTION_HISTORY_CLEAR);
                                boolean isWipe = isEmpty || isClear;
                                if (isWipe || (did > 0L && mid > 0 && mo.messageOwner != null && (mo.deleted || mo.messageOwner.edit_date == 0))) {
                                    Log.i(TAG, "[DEL] replaceMO did=" + did + " mid=" + mid + " type=" + mo.type
                                            + " del=" + mo.deleted
                                            + " owner=" + (mo.messageOwner != null ? mo.messageOwner.getClass().getSimpleName() : "null")
                                            + " act=" + (moOwn != null && gf(moOwn, "action") != null ? gf(moOwn, "action").getClass().getSimpleName() : "none")
                                            + " wipe=" + isWipe
                                            + " msgLen=" + (mo.messageOwner != null && mo.messageOwner.message != null ? mo.messageOwner.message.length() : -1));
                                }
                                if (isWipe && mid > 0 && !DeletionBypass.consumeUi(did, mid)) {
                                    if (keep == null) {
                                        keep = new ArrayList();
                                        for (int j = 0; j < i; j++) keep.add(list.get(j));
                                    }
                                    if (blockedMids == null) blockedMids = new ArrayList<>();
                                    blockedMids.add(Integer.valueOf(mid));
                                    continue;
                                }
                                if (keep != null) keep.add(obj);
                            }
                            if (blockedMids != null && !blockedMids.isEmpty()) {
                                Main.addDeleted(did, blockedMids);
                                saveDeletedBatch(did, blockedMids);
                                param.args[0] = keep;
                                if (keep.isEmpty()) {
                                    param.setResult(null);
                                }
                                Main.forceUpdateViews(ca.getCurrentAccount(), did, blockedMids);
                            }
                        } catch (Throwable t) {
                            Main.err("hkReplaceMsg", new Exception(t));
                        }
                    }
                }));
            } catch (Throwable t) {
                Main.err("hkReplaceMsg.hook", new Exception(t));
            }
            try {
                for (Method m : MessagesStorage.class.getDeclaredMethods()) {
                    if (!"putMessages".equals(m.getName())) continue;
                    Class<?>[] pts = m.getParameterTypes();
                    if (pts.length >= 7 && pts[0] == ArrayList.class) {
                        m.setAccessible(true);
                        this.hooks.add(XposedBridge.hookMethod(m, new XC_MethodHook() {
                            @Override
                            public void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                                try {
                                    if (!Main.cfg.b("save_deleted", true) || Main.db == null) return;
                                    ArrayList list = (ArrayList) param.args[0];
                                    if (list == null || list.isEmpty()) return;
                                    ArrayList keep = null;
                                    for (int i = 0, n = list.size(); i < n; i++) {
                                        Object obj = list.get(i);
                                        if (!isInst(obj, CLS_MESSAGE)) {
                                            if (keep != null) keep.add(obj);
                                            continue;
                                        }
                                        boolean isWipe = isInst(obj, CLS_MESSAGE_EMPTY) || isInst(gf(obj, "action"), CLS_ACTION_HISTORY_CLEAR);
                                        int msgId = gi(obj, "id", 0);
                                        if (isWipe && msgId > 0) {
                                            long did = 0L;
                                            try { did = Main.msgGetDialogIdCompat(obj); } catch (Throwable ignored) {}
                                            if (did != 0L && did != 489000L && !Main.purgeDialogs.contains(Long.valueOf(did))
                                                    && (Main.cfg.b("save_bot_chats", false) || !Main.isBotDialog(did))
                                                    && !DeletionBypass.consumeStorage(did, msgId)) {
                                                Log.i(TAG, "[DEL] putMsg blocked did=" + did + " mid=" + msgId + " cls=" + obj.getClass().getSimpleName());
                                                if (keep == null) {
                                                    keep = new ArrayList();
                                                    for (int j = 0; j < i; j++) keep.add(list.get(j));
                                                }
                                                Main.addDeleted(did, Collections.singletonList(Integer.valueOf(msgId)));
                                                saveDeletedBatch(did, Collections.singletonList(Integer.valueOf(msgId)));
                                                continue;
                                            }
                                        }
                                        if (keep != null) keep.add(obj);
                                    }
                                    if (keep != null) {
                                        param.args[0] = keep;
                                        if (keep.isEmpty()) {
                                            param.setResult(null);
                                        }
                                    }
                                } catch (Throwable ignored) {}
                            }
                        }));
                    }
                }
            } catch (Throwable t) {
                Main.err("hkPutMessages", new Exception(t));
            }
        }

        private void hkChannelTitle() {
            Field mcAccTmp = null;
            try {
                mcAccTmp = org.telegram.messenger.BaseController.class.getDeclaredField("currentAccount");
                mcAccTmp.setAccessible(true);
            } catch (Throwable ignored) {}
            final Field fMcAcc = mcAccTmp;
            try {
                Method mPutChat = MessagesController.class.getDeclaredMethod("putChat", CLS_CHAT, Boolean.TYPE);
                this.hooks.add(XposedBridge.hookMethod(mPutChat, new XC_MethodHook() {
                    @Override
                    public void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                        try {
                            if (!Main.cfg.b("track_channel_title", false)) {
                                return;
                            }
                            Object chat = param.args[0];
                            String title = chat != null ? gs(chat, "title") : null;
                            if (chat != null && chatIsChannel(chat) && !gb(chat, "megagroup", false) && title != null && !title.isEmpty()) {
                                int acc = UserConfig.selectedAccount;
                                if (fMcAcc != null && param.thisObject != null) {
                                    try { acc = fMcAcc.getInt(param.thisObject); } catch (Throwable ignored) {}
                                }
                                Main.onChannelTitleSeen(acc, gl(chat, "id", 0L), title);
                            }
                        } catch (Throwable ignored) {}
                    }
                }));
            } catch (Throwable t) {
                Main.err("hkChannelTitle.putChat", new Exception(t));
            }
            try {
                Method mPutChats = MessagesController.class.getDeclaredMethod("putChats", ArrayList.class, Boolean.TYPE);
                this.hooks.add(XposedBridge.hookMethod(mPutChats, new XC_MethodHook() {
                    @Override
                    public void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                        try {
                            if (!Main.cfg.b("track_channel_title", false)) {
                                return;
                            }
                            ArrayList chats = (ArrayList) param.args[0];
                            if (chats == null) {
                                return;
                            }
                            int acc = UserConfig.selectedAccount;
                            if (fMcAcc != null && param.thisObject != null) {
                                try { acc = fMcAcc.getInt(param.thisObject); } catch (Throwable ignored) {}
                            }
                            for (int i = 0, n = chats.size(); i < n; i++) {
                                Object o = chats.get(i);
                                if (isInst(o, CLS_CHAT)) {
                                    String title = gs(o, "title");
                                    if (chatIsChannel(o) && !gb(o, "megagroup", false) && title != null && !title.isEmpty()) {
                                        Main.onChannelTitleSeen(acc, gl(o, "id", 0L), title);
                                    }
                                }
                            }
                        } catch (Throwable ignored) {}
                    }
                }));
            } catch (Throwable t) {
                Main.err("hkChannelTitle.putChats", new Exception(t));
            }
            try {
                Method mUpdText = MessageObject.class.getDeclaredMethod("updateMessageText", java.util.AbstractMap.class, java.util.AbstractMap.class, LongSparseArray.class, LongSparseArray.class);
                mUpdText.setAccessible(true);
                this.hooks.add(XposedBridge.hookMethod(mUpdText, new XC_MethodHook() {
                    @Override
                    public void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                        try {
                            if (!Main.cfg.b("track_channel_title", false)) {
                                return;
                            }
                            MessageObject mo = (MessageObject) param.thisObject;
                            Object moOwn = getMessageOwnerCompat(mo);
                            Object moAct = moOwn != null ? gf(moOwn, "action") : null;
                            if (moOwn == null || !isInst(moAct, CLS_ACTION_CHAT_EDIT_TITLE)) {
                                return;
                            }
                            Object moPeer = gf(moOwn, "peer_id");
                            long cid = moPeer != null ? gl(moPeer, "channel_id", 0L) : 0L;
                            if (cid == 0L) {
                                return;
                            }
                            String newTitle = gs(moAct, "title");
                            if (newTitle == null || newTitle.isEmpty()) {
                                return;
                            }
                            Object chat = null;
                            try {
                                if (param.args != null && param.args.length > 1 && param.args[1] instanceof java.util.AbstractMap) {
                                    Object cObj = ((java.util.AbstractMap) param.args[1]).get(Long.valueOf(cid));
                                    if (isInst(cObj, CLS_CHAT)) {
                                        chat = cObj;
                                    }
                                }
                                if (chat == null && param.args != null && param.args.length > 3 && param.args[3] instanceof LongSparseArray) {
                                    Object cObj = ((LongSparseArray) param.args[3]).get(cid);
                                    if (isInst(cObj, CLS_CHAT)) {
                                        chat = cObj;
                                    }
                                }
                                if (chat == null) {
                                    chat = getChatCompat(MessagesController.getInstance(mo.currentAccount), cid);
                                }
                            } catch (Throwable ignored) {}
                            if (chat != null && (!chatIsChannel(chat) || gb(chat, "megagroup", false))) {
                                return;
                            }
                            String oldTitle = Main.findPrevChannelTitle(cid, mo.getId(), newTitle);
                            if (oldTitle != null && !oldTitle.isEmpty() && !oldTitle.equals(newTitle)) {
                                mo.messageText = Main.isRu()
                                        ? ("Канал изменил название с «" + oldTitle + "» на «" + newTitle + "»")
                                        : ("Channel changed name from «" + oldTitle + "» to «" + newTitle + "»");
                            }
                        } catch (Throwable ignored) {}
                    }
                }));
            } catch (Throwable t) {
                Main.err("hkChannelTitle.updateMessageText", new Exception(t));
            }
        }

        private void hkSetMsg() {
            try {
                XC_MethodHook setMsgHook = new XC_MethodHook() {
                    @Override
                    public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
                        try {
                            ChatMessageCell cell = (ChatMessageCell) methodHookParam.thisObject;
                            MessageObject mo = (methodHookParam.args != null && methodHookParam.args.length > 0 && methodHookParam.args[0] instanceof MessageObject)
                                    ? (MessageObject) methodHookParam.args[0]
                                    : cell.getMessageObject();
                            if (Main.cfg.b("del_show_opacity", true)) {
                                boolean isDel = mo != null && isCellDeleted(cell, mo);
                                float a = isDel ? delOp() : 1.0f;
                                try {
                                    if (cell.getTransitionAlpha() != a) {
                                        cell.setTransitionAlpha(a);
                                    }
                                } catch (Throwable ignored) {}
                                try {
                                    if (cell.getAlpha() != a) {
                                        cell.setAlpha(a);
                                    }
                                } catch (Throwable ignored) {}
                            }
                            if ((Main.cfg.b("presence_track", false) || Main.cfg.b("save_last_online", false))
                                    && mo != null && !mo.isDateObject && !mo.isOutOwner()
                                    && mo.messageOwner != null && mo.messageOwner.id > 0 && mo.messageOwner.date > 0
                                    && isInst(gf(getMessageOwnerCompat(mo), "from_id"), CLS_PEER_USER)
                                    && gl(gf(getMessageOwnerCompat(mo), "from_id"), "user_id", 0L) > 0) {
                                long ts = mo.messageOwner.edit_date > mo.messageOwner.date ? mo.messageOwner.edit_date : mo.messageOwner.date;
                                Main.presenceRecord(gl(gf(getMessageOwnerCompat(mo), "from_id"), "user_id", 0L), ts);
                            }
                        } catch (Throwable t) {}
                    }
                };
                Method target6 = null;
                Method targetFallback = null;
                Method targetContent = null;
                for (Method method : ChatMessageCell.class.getDeclaredMethods()) {
                    String mName = method.getName();
                    int pc = method.getParameterTypes().length;
                    if ("setMessageObject".equals(mName)) {
                        if (pc == 6) {
                            target6 = method;
                        } else if (pc >= 4 && targetFallback == null) {
                            targetFallback = method;
                        }
                    } else if ("setMessageContent".equals(mName) && pc == 6) {
                        targetContent = method;
                    }
                }
                Method target = target6 != null ? target6 : targetFallback;
                if (target != null) {
                    target.setAccessible(true);
                    this.hooks.add(XposedBridge.hookMethod(target, setMsgHook));
                }
                if (targetContent != null) {
                    targetContent.setAccessible(true);
                    this.hooks.add(XposedBridge.hookMethod(targetContent, setMsgHook));
                }
            } catch (Exception e) {
                Main.err("hkSM", e);
            }
        }

        private static boolean isCellDeleted(ChatMessageCell cell, MessageObject mo) {
            if (mo == null) {
                return false;
            }
            if (mo.isSending() || (mo.messageOwner != null && mo.messageOwner.send_state != 0)) {
                return false;
            }
            if (mo.deleted) {
                return true;
            }
            if (Main.deletedStore.isEmpty()) {
                return false;
            }
            long did = 0L;
            try {
                did = mo.getDialogId();
                if (did == -999999999L) {
                    return true;
                }
            } catch (Throwable t) {}
            if (did != 0L && !Main.hasDeletedForDialog(did)) {
                return false;
            }
            try {
                Object group = cell != null ? cell.getCurrentMessagesGroup() : null;
                ArrayList<Object> gMsgs = group != null ? gList(group, "messages") : null;
                if (gMsgs != null && !gMsgs.isEmpty()) {
                    for (Object moItem : gMsgs) {
                        if (moItem instanceof MessageObject) {
                            MessageObject m = (MessageObject) moItem;
                            if (m.deleted || Main.isDeletedMsg(m)) {
                                return true;
                            }
                        }
                    }
                    return false;
                }
            } catch (Throwable t) {}
            return Main.isDeletedMsg(mo);
        }

        private final ThreadLocal<ArrayList<Integer>> outboundsSaveStack = new ThreadLocal<>();

        private void hkDrawOutbounds() {

            try {

                for (Method m : ChatMessageCell.class.getDeclaredMethods()) {

                    if ("drawOutboundsContent".equals(m.getName()) && m.getParameterTypes().length == 1 && m.getParameterTypes()[0] == Canvas.class) {

                        m.setAccessible(true);

                        this.hooks.add(XposedBridge.hookMethod(m, new XC_MethodHook() {

                            @Override

                            public void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {

                                int saveCount = -1;

                                try {

                                    if (!Main.cfg.b("del_show_opacity", true) || Main.deletedStore.isEmpty()) {

                                        return;

                                    }

                                    ChatMessageCell cell = (ChatMessageCell) param.thisObject;

                                    MessageObject mo = cell.getMessageObject();

                                    if (mo == null || !isCellDeleted(cell, mo)) {

                                        return;

                                    }

                                    float transitionAlpha = cell.getAlpha();

                                    try {

                                        transitionAlpha = Math.min(cell.getTransitionAlpha(), transitionAlpha);

                                    } catch (Throwable ignored) {}

                                    if (transitionAlpha < 1.0f) {

                                        Canvas canvas = (Canvas) param.args[0];

                                        int w = cell.getWidth();

                                        int h = cell.getHeight();

                                        if (w > 0 && h > 0) {

                                            saveCount = canvas.saveLayerAlpha(0, 0, w, h, (int) (transitionAlpha * 255.0f));

                                        } else {

                                            saveCount = canvas.saveLayerAlpha(null, (int) (transitionAlpha * 255.0f));

                                        }

                                    }

                                } catch (Throwable t) {}

                                if (saveCount >= 0) {

                                    ArrayList<Integer> stack = outboundsSaveStack.get();

                                    if (stack == null) {

                                        stack = new ArrayList<>(4);

                                        outboundsSaveStack.set(stack);

                                    }

                                    stack.add(Integer.valueOf(saveCount));

                                } else {

                                    ArrayList<Integer> stack = outboundsSaveStack.get();

                                    if (stack != null && !stack.isEmpty()) {

                                        stack.add(Integer.valueOf(-1));

                                    }

                                }

                            }

                            @Override

                            public void afterHookedMethod(XC_MethodHook.MethodHookParam param) {

                                try {

                                    ArrayList<Integer> stack = outboundsSaveStack.get();

                                    if (stack != null && !stack.isEmpty()) {

                                        int saveCount = stack.remove(stack.size() - 1).intValue();

                                        if (stack.isEmpty()) {

                                            outboundsSaveStack.remove();

                                        }

                                        if (saveCount >= 0) {

                                            Canvas canvas = (Canvas) param.args[0];

                                            canvas.restoreToCount(saveCount);

                                        }

                                    }

                                } catch (Throwable t) {}

                            }

                        }));

                        break;

                    }

                }

            } catch (Exception e) {

                Main.err("hkDrawOutbounds", e);

            }

        }

        // ============ re:extera MeasureTime: метка удалённого сообщения ============

        // Вставляется ПОСЛЕ нативного measureTime — в самый момент, когда Telegram

        // формирует строку времени, поэтому метка не теряется при перерисовках

        // (в отличие от старого подхода с правкой currentTimeString в setMessageObject).

        private static final int EMOJI_DRAWABLE_CACHE_MESSAGES = 0;

        private static final Map<ChatMessageCell, AnimatedEmojiDrawable> deletedEmojiDrawables = new WeakHashMap<>();

        private static final Map<ChatMessageCell, View.OnAttachStateChangeListener> deletedEmojiListeners = new WeakHashMap<>();

        private static long deletedMarkEmojiId() {

            try {

                return Main.cfg.prefs().getLong("del_mark_emoji_id", 0L);

            } catch (Exception e) {

                return 0L;

            }

        }

        private static int deletedMarkColor() {

            try {

                return Main.cfg.i("del_mark_color", 0);

            } catch (Exception e) {

                return 0;

            }

        }

        static String deletedMarkText() {

            try {

                String s = Main.cfg.s("del_custom_label", "");

                return s != null ? s : "";

            } catch (Exception e) {

                return "";

            }

        }

        private static synchronized void bindDeletedEmojiDrawable(ChatMessageCell cell, AnimatedEmojiDrawable drawable) {

            AnimatedEmojiDrawable oldDrawable = deletedEmojiDrawables.put(cell, drawable);

            if (oldDrawable != null && oldDrawable != drawable) {

                oldDrawable.removeView(cell);

            }

            drawable.addView(cell);

            if (!deletedEmojiListeners.containsKey(cell)) {

                WeakReference<ChatMessageCell> cellReference = new WeakReference<>(cell);

                View.OnAttachStateChangeListener listener = new View.OnAttachStateChangeListener() {

                    @Override

                    public void onViewAttachedToWindow(View view) {

                        ChatMessageCell attachedCell = cellReference.get();

                        if (attachedCell == null) {

                            return;

                        }

                        AnimatedEmojiDrawable attachedDrawable = deletedEmojiDrawables.get(attachedCell);

                        if (attachedDrawable != null) {

                            attachedDrawable.addView(attachedCell);

                        }

                    }

                    @Override

                    public void onViewDetachedFromWindow(View view) {

                        ChatMessageCell detachedCell = cellReference.get();

                        if (detachedCell == null) {

                            return;

                        }

                        AnimatedEmojiDrawable detachedDrawable = deletedEmojiDrawables.get(detachedCell);

                        if (detachedDrawable != null) {

                            detachedDrawable.removeView(detachedCell);

                        }

                    }

                };

                deletedEmojiListeners.put(cell, listener);

                cell.addOnAttachStateChangeListener(listener);

            }

        }

        private static synchronized void unbindDeletedEmojiDrawable(ChatMessageCell cell) {

            AnimatedEmojiDrawable drawable = deletedEmojiDrawables.remove(cell);

            if (drawable != null) {

                drawable.removeView(cell);

            }

            View.OnAttachStateChangeListener listener = deletedEmojiListeners.remove(cell);

            if (listener != null) {

                cell.removeOnAttachStateChangeListener(listener);

            }

        }

        private static SpannableStringBuilder buildDeletedPrefix(ChatMessageCell cell, TextPaint paint) {
            SpannableStringBuilder builder;
            String mark = deletedMarkText();
            int color = deletedMarkColor();
            if (mark != null && !mark.isEmpty()) {
                unbindDeletedEmojiDrawable(cell);
                builder = new SpannableStringBuilder(mark);
                if (color != 0) {
                    builder.setSpan(new ForegroundColorSpan(color), 0, builder.length(), 33);
                }
                return builder;
            }
            long emojiId = deletedMarkEmojiId();
            if (emojiId != 0L) {
                try {
                    AnimatedEmojiDrawable drawable = AnimatedEmojiDrawable.make(UserConfig.selectedAccount, EMOJI_DRAWABLE_CACHE_MESSAGES, emojiId);
                    bindDeletedEmojiDrawable(cell, drawable);
                    builder = new SpannableStringBuilder(".");
                    ColoredImageSpan span = new ColoredImageSpan(drawable);
                    span.recolorDrawable = false;
                    span.setRelativeSize(paint.getFontMetricsInt());
                    builder.setSpan(span, 0, builder.length(), 33);
                    return builder;
                } catch (Throwable t) {
                }
            }
            unbindDeletedEmojiDrawable(cell);
            Drawable icon = Main.getDeletedIcon();
            if (icon != null) {
                builder = new SpannableStringBuilder("....");
                DeletedIconSpan span = new DeletedIconSpan(icon, color);
                span.setRelativeSize(paint.getFontMetricsInt());
                builder.setSpan(span, 0, builder.length(), 33);
                return builder;
            }
            return new SpannableStringBuilder("\uD83D\uDDD1");
        }

        private static void appendDeletedMark(ChatMessageCell cell, MessageObject mo) {
            try {
                if (!Main.cfg.b("del_show_mark", true)) return;
                ef();
                if (fTs == null || fTw == null) return;
                Object rawTs = fTs.get(cell);
                if (rawTs == null) return;
                CharSequence currentTimeString = (CharSequence) rawTs;

                if (currentTimeString.toString().startsWith(MARK_GUARD)) {
                    return;
                }

                TextPaint paint = null;
                if (fTp != null) {
                    try {
                        paint = (TextPaint) fTp.get(null);
                    } catch (Throwable ignored) {}
                }
                if (paint == null) return;

                SpannableStringBuilder prefix = buildDeletedPrefix(cell, paint);
                if (prefix == null) return;

                SpannableStringBuilder builderTime;
                if (currentTimeString instanceof SpannableStringBuilder) {
                    builderTime = (SpannableStringBuilder) currentTimeString;
                } else {
                    builderTime = new SpannableStringBuilder(currentTimeString);
                }

                prefix.append(" ");
                builderTime.insert(0, prefix);
                builderTime.insert(0, MARK_GUARD);
                fTs.set(cell, builderTime);

                int extraWidth;
                ColoredImageSpan[] imageSpans = prefix.getSpans(0, prefix.length(), ColoredImageSpan.class);
                if (imageSpans != null && imageSpans.length > 0) {
                    extraWidth = imageSpans[0].getSize(paint, prefix, 0, prefix.length(), paint.getFontMetricsInt()) + (int) Math.ceil(paint.measureText(" "));
                } else {
                    extraWidth = (int) Math.ceil(paint.measureText(prefix, 0, prefix.length()));
                }

                try {
                    int currentTw = fTw.getInt(cell);
                    fTw.setInt(cell, currentTw + extraWidth);
                } catch (Throwable ignored) {}

                if (fW != null) {
                    try {
                        int currentW = fW.getInt(cell);
                        fW.setInt(cell, currentW + extraWidth);
                    } catch (Throwable ignored) {}
                }

                if (Main.cfg.b("del_show_opacity", true)) {
                    float a = delOp();
                    try {
                        if (cell.getTransitionAlpha() != a) {
                            cell.setTransitionAlpha(a);
                        }
                    } catch (Throwable ignored) {}
                    try {
                        if (cell.getAlpha() != a) {
                            cell.setAlpha(a);
                        }
                    } catch (Throwable ignored) {}
                }
            } catch (Throwable t) {
                Main.err("appendDeletedMark", new Exception(t));
            }
        }

        private void hkMeasureTime() {
            try {
                Method m = ChatMessageCell.class.getDeclaredMethod("measureTime", MessageObject.class);
                m.setAccessible(true);
                this.hooks.add(XposedBridge.hookMethod(m, new XC_MethodHook() {
                    @Override
                    public void afterHookedMethod(MethodHookParam param) {
                        try {
                            MessageObject mo = (MessageObject) param.args[0];
                            ChatMessageCell cell = (ChatMessageCell) param.thisObject;
                            if (mo == null) mo = cell.getMessageObject();
                            if (mo == null) return;
                            if (!mo.deleted && (Main.deletedStore.isEmpty() || !Main.hasDeletedForDialog(mo.getDialogId()))) return;
                            if (isCellDeleted(cell, mo)) {
                                appendDeletedMark(cell, mo);
                            }
                        } catch (Throwable t) {}
                    }
                }));
            } catch (Exception e) {
                Main.err("hkMT", e);
            }
        }

        private void hkDelMsgs() {
            try {
                for (Method method : MessagesController.class.getDeclaredMethods()) {
                    if ("deleteMessages".equals(method.getName())) {
                        Class<?>[] parameterTypes = method.getParameterTypes();
                        if (parameterTypes.length >= 7 && parameterTypes[0] == ArrayList.class && parameterTypes[1] == ArrayList.class && "EncryptedChat".equals(parameterTypes[2].getSimpleName()) && parameterTypes[3] == Long.TYPE && parameterTypes[4] == Integer.TYPE && parameterTypes[5] == Boolean.TYPE && parameterTypes[6] == Integer.TYPE) {
                            this.hooks.add(XposedBridge.hookMethod(method, new XC_MethodHook() {
                                public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
                                    try {
                                        ArrayList<Integer> ids = (ArrayList<Integer>) methodHookParam.args[0];
                                        if (ids == null || ids.isEmpty() || !Main.cfg.b("save_deleted", true) || Main.db == null) {
                                            return;
                                        }
                                        final long did = ((Number) methodHookParam.args[3]).longValue();
                                        int channel_id = ((Number) methodHookParam.args[4]).intValue();
                                        long effDid = did;
                                        if (channel_id != 0) {
                                            effDid = -1000000000000L - channel_id;
                                        } else if (did < -1000000000000L) {
                                            channel_id = (int) (-did - 1000000000000L);
                                        }

                                        final long effectiveDid = effDid;
                                        final int effectiveChannelId = channel_id;

                                        if (effectiveDid == 0 || effectiveDid == 489000L || Main.purgeDialogs.contains(Long.valueOf(effectiveDid))) {
                                            return;
                                        }
                                        boolean isEncrypted = methodHookParam.args[2] != null;
                                        final int currentAccount = UserConfig.selectedAccount;

                                        HashSet<Integer> alreadyDeleted = new HashSet<>();
                                        if (!isEncrypted) {
                                            for (Integer id : ids) {
                                                if (id != null) {
                                                    int v = id.intValue();
                                                    if (Main.isDeletedMsg(effectiveDid, v) || (did != 0 && Main.isDeletedMsg(did, v))) {
                                                        alreadyDeleted.add(id);
                                                    }
                                                }
                                            }
                                        }

                                        ArrayList<Integer> notYetDeleted = new ArrayList<>();
                                        for (Integer id : ids) {
                                            if (id != null && !alreadyDeleted.contains(id)) {
                                                notYetDeleted.add(id);
                                            }
                                        }

                                        if (!alreadyDeleted.isEmpty()) {
                                            final ArrayList<Integer> purgeCopy = new ArrayList<>(alreadyDeleted);
                                            Main.removeDeleted(effectiveDid, purgeCopy);
                                            if (did != 0 && did != effectiveDid) {
                                                Main.removeDeleted(did, purgeCopy);
                                            }
                                            DeletionBypass.allowPurge(effectiveDid, purgeCopy);
                                            if (did != 0 && did != effectiveDid) {
                                                DeletionBypass.allowPurge(did, purgeCopy);
                                            }
                                        }

                                        boolean skipOwn = Main.cfg.b("track_own_deletions", false);
                                        if (skipOwn && !notYetDeleted.isEmpty()) {
                                            DeletionBypass.allow(effectiveDid, notYetDeleted);
                                            if (did != 0 && did != effectiveDid) DeletionBypass.allow(did, notYetDeleted);
                                        }
                                    } catch (Exception e) {
                                        Main.err("hkDelMsgs", e);
                                    }
                                }
                            }));
                        }
                    }
                }
            } catch (Exception e) {
                Main.err("hkDelMsgs", e);
            }
        }

        private void hkCanDel() {

            try {

                this.hooks.add(XposedBridge.hookMethod(MessageObject.class.getDeclaredMethod("canDeleteMessage", Boolean.TYPE, CLS_CHAT), new XC_MethodHook() {

                    public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {

                        if (Main.deletedStore.isEmpty() || Main.db == null || !Main.db.isRem((MessageObject) methodHookParam.thisObject)) {

                            return;

                        }

                        methodHookParam.setResult(true);

                    }

                }));

            } catch (Exception e) {

            }

        }

        private void hkCanFwd() {

            try {

                this.hooks.add(XposedBridge.hookMethod(MessageObject.class.getDeclaredMethod("canForwardMessage", new Class[0]), new XC_MethodHook() {

                    public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {

                        if (Main.cfg.b("bypass_noforward", false)) {

                            methodHookParam.setResult(true);

                        }

                    }

                }));

            } catch (Exception e) {

            }

        }

        private void hkCreateMenu() {
            try {
                Field fUInfoTmp = null;
                Field fSelTmp = null;
                try {
                    fUInfoTmp = ChatActivity.class.getDeclaredField("userInfo");
                    fUInfoTmp.setAccessible(true);
                } catch (Throwable ignored) {}
                try {
                    fSelTmp = ChatActivity.class.getDeclaredField("selectedObject");
                    fSelTmp.setAccessible(true);
                } catch (Throwable ignored) {}
                final Field fUInfo = fUInfoTmp;
                final Field fSel = fSelTmp;

                for (Method m : ChatActivity.class.getDeclaredMethods()) {
                    if ("createMenu".equals(m.getName())) {
                        m.setAccessible(true);
                        this.hooks.add(XposedBridge.hookMethod(m, new XC_MethodHook() {
                            private final ThreadLocal<List<Object>> hiddenTL = new ThreadLocal<>();
                            private Boolean origReadDatesPrivate = null;
                            private Integer origExpirePeriod = null;

                            @Override
                            public void beforeHookedMethod(MethodHookParam param) {
                                try {
                                    if (param.thisObject instanceof ChatActivity) {
                                        ChatActivity ca = (ChatActivity) param.thisObject;
                                        HookManager.this.currentCa = ca;
                                        if (fUInfo != null) {
                                            try {
                                                Object uf = fUInfo.get(ca);
                                                if (uf != null && gb(uf, "read_dates_private", false)) {
                                                    origReadDatesPrivate = Boolean.TRUE;
                                                    sf(uf, "read_dates_private", Boolean.FALSE);
                                                }
                                            } catch (Throwable ignored) {}
                                        }
                                        MessagesController mc = ca.getMessagesController();
                                        if (mc != null && fPmReadDateExpirePeriod != null) {
                                            try {
                                                int curExp = fPmReadDateExpirePeriod.getInt(mc);
                                                if (curExp < 1000000000) {
                                                    origExpirePeriod = Integer.valueOf(curExp);
                                                    fPmReadDateExpirePeriod.setInt(mc, Integer.MAX_VALUE);
                                                }
                                            } catch (Throwable ignored) {}
                                        }
                                    }
                                    if (!Main.cfg.b("bypass_noforward", false)) return;
                                    if (param.args != null) {
                                        List<Object> hidden = null;
                                        for (Object a : param.args) {
                                            if (a instanceof MessageObject) {
                                                Object own = getMessageOwnerCompat((MessageObject) a);
                                                if (own != null && gb(own, "noforwards", false)) {
                                                    if (hidden == null) hidden = new ArrayList<>();
                                                    sf(own, "noforwards", Boolean.FALSE);
                                                    hidden.add(own);
                                                }
                                            }
                                        }
                                        if (hidden != null) hiddenTL.set(hidden);
                                    }
                                } catch (Throwable t) {}
                            }

                            @Override
                            public void afterHookedMethod(MethodHookParam param) {
                                try {
                                    ChatActivity caRef = HookManager.this.currentCa;
                                    HookManager.this.currentCa = null;
                                    if (caRef != null) {
                                        if (origReadDatesPrivate != null) {
                                            if (fUInfo != null) {
                                                try {
                                                    Object uf = fUInfo.get(caRef);
                                                    if (uf != null) {
                                                        sf(uf, "read_dates_private", origReadDatesPrivate);
                                                    }
                                                } catch (Throwable ignored) {}
                                            }
                                            origReadDatesPrivate = null;
                                        }
                                        MessagesController mc = caRef.getMessagesController();
                                        if (mc != null && origExpirePeriod != null) {
                                            if (fPmReadDateExpirePeriod != null) {
                                                try {
                                                    fPmReadDateExpirePeriod.setInt(mc, origExpirePeriod.intValue());
                                                } catch (Throwable ignored) {}
                                            }
                                            origExpirePeriod = null;
                                        }

                                        // Restore from cloud context menu item
                                        if (Boolean.TRUE.equals(param.getResult())) {
                                            final ChatActivity chatAct = caRef;
                                            MessageObject selMsg = null;
                                            if (param.args != null && param.args.length > 0 && param.args[0] instanceof org.telegram.ui.Cells.ChatMessageCell) {
                                                selMsg = ((org.telegram.ui.Cells.ChatMessageCell) param.args[0]).getMessageObject();
                                            }
                                            if (selMsg == null && fSel != null) {
                                                try {
                                                    selMsg = (MessageObject) fSel.get(chatAct);
                                                } catch (Throwable ignored) {}
                                            }
                                            final MessageObject selectedMsg = selMsg;
                                            if (selectedMsg != null && (selectedMsg.deleted || Main.isDeletedMsg(selectedMsg))) {
                                                if (chatAct.scrimPopupWindow != null && chatAct.scrimPopupWindow.getContentView() instanceof ViewGroup) {
                                                    ViewGroup contentView = (ViewGroup) chatAct.scrimPopupWindow.getContentView();
                                                    ViewGroup popupLayout = findActionBarPopupWindowLayout(contentView);
                                                    if (popupLayout != null) {
                                                        org.telegram.ui.ActionBar.ActionBarMenuSubItem restoreItem = new org.telegram.ui.ActionBar.ActionBarMenuSubItem(chatAct.getParentActivity(), true, true);
                                                        restoreItem.setTextAndIcon(tr("Восстановить из облака","Restore from cloud"), resDrawable("msg_retry"));
                                                        restoreItem.setOnClickListener(new View.OnClickListener() {
                                                            @Override
                                                            public void onClick(View v) {
                                                                if (chatAct.scrimPopupWindow != null) {
                                                                    chatAct.scrimPopupWindow.dismiss();
                                                                }
                                                                restoreMessageFromCloud(chatAct, selectedMsg);
                                                            }
                                                        });
                                                        popupLayout.addView(restoreItem);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    List<Object> hidden = hiddenTL.get();
                                    if (hidden != null) {
                                        hiddenTL.remove();
                                        for (Object msg : hidden) {
                                            if (msg != null) sf(msg, "noforwards", Boolean.TRUE);
                                        }
                                    }
                                } catch (Throwable t) {
                                    HookManager.this.currentCa = null;
                                }
                            }
                        }));
                    }
                }
            } catch (Throwable t) {}
        }

        private void hkNoFwdBypass() {

            XC_MethodHook xC_MethodHook = new XC_MethodHook() {

                public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {

                    if (Main.cfg.b("bypass_noforward", false)) {

                        methodHookParam.setResult(false);

                    }

                }

            };

            for (Method method : MessagesController.class.getDeclaredMethods()) {

                if ("isChatNoForwards".equals(method.getName()) || "isUserNoForwards".equals(method.getName()) || "isPeerNoForwards".equals(method.getName())) {

                    try {

                        this.hooks.add(XposedBridge.hookMethod(method, xC_MethodHook));

                    } catch (Exception e) {

                    }

                }

            }

            try {

                this.hooks.add(XposedBridge.hookMethod(ChatActivity.class.getDeclaredMethod("hasSelectedNoforwardsMessage", new Class[0]), xC_MethodHook));
            } catch (Exception e2) {
            }

            // re:extera showForwardActionsDuring wrapper
            try {
                for (Method m : ChatActivity.class.getDeclaredMethods()) {
                    String name = m.getName();
                    if ("fillMessageMenu".equals(name) || "processSelectedOption".equals(name) || "addToSelectedMessages".equals(name) || "openForward".equals(name)) {
                        m.setAccessible(true);
                        this.hooks.add(XposedBridge.hookMethod(m, new XC_MethodHook() {
                            private final ThreadLocal<java.util.ArrayDeque<List<Object>>> hiddenStack = new ThreadLocal<>();

                            @Override
                            public void beforeHookedMethod(MethodHookParam param) {
                                try {
                                    if (!Main.cfg.b("bypass_noforward", false)) return;
                                    List<Object> hidden = new ArrayList<>();
                                    if (param.args != null) {
                                        for (Object a : param.args) {
                                            if (a instanceof MessageObject) {
                                                Object own = getMessageOwnerCompat((MessageObject) a);
                                                if (own != null && gb(own, "noforwards", false)) {
                                                    sf(own, "noforwards", Boolean.FALSE);
                                                    hidden.add(own);
                                                }
                                            }
                                        }
                                    }
                                    java.util.ArrayDeque<List<Object>> st = hiddenStack.get();
                                    if (st == null) {
                                        st = new java.util.ArrayDeque<>();
                                        hiddenStack.set(st);
                                    }
                                    st.push(hidden);
                                } catch (Throwable t) {}
                            }

                            @Override
                            public void afterHookedMethod(MethodHookParam param) {
                                try {
                                    java.util.ArrayDeque<List<Object>> st = hiddenStack.get();
                                    if (st != null && !st.isEmpty()) {
                                        List<Object> hidden = st.pop();
                                        for (Object msg : hidden) {
                                            if (msg != null) sf(msg, "noforwards", Boolean.TRUE);
                                        }
                                        if (st.isEmpty()) hiddenStack.remove();
                                    }
                                } catch (Throwable t) {}
                            }
                        }));
                    }
                }
            } catch (Throwable t) {}

            try {
                for (Method method2 : SendMessagesHelper.class.getDeclaredMethods()) {

                    if ("sendMessage".equals(method2.getName()) && method2.getParameterTypes().length == 1 && method2.getParameterTypes()[0].getSimpleName().contains("SendMessageParams")) {

                        this.hooks.add(XposedBridge.hookMethod(method2, new XC_MethodHook() {

                            public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {

                                if (Main.cfg.b("bypass_noforward", false)) {

                                    try {

                                        Main.sf(methodHookParam.args[0], "noforwards", false);

                                    } catch (Exception e3) {

                                    }

                                }

                            }

                        }));

                        return;

                    }

                }

            } catch (Exception e3) {

            }

        }

        private static ViewGroup findActionBarPopupWindowLayout(ViewGroup root) {
            if (root == null) return null;
            if (root.getClass().getSimpleName().contains("ActionBarPopupWindowLayout")) {
                return root;
            }
            for (int i = 0; i < root.getChildCount(); i++) {
                View child = root.getChildAt(i);
                if (child instanceof ViewGroup) {
                    ViewGroup res = findActionBarPopupWindowLayout((ViewGroup) child);
                    if (res != null) return res;
                }
            }
            return null;
        }

        private static void restoreMessageFromCloud(final ChatActivity ca, final MessageObject selectedMsg) {
            if (ca == null || selectedMsg == null) return;
            try {
                final long did = selectedMsg.getDialogId();
                final int mid = selectedMsg.getId();
                final int account = ca.getCurrentAccount();

                // 1. Remove deleted markers
                Main.removeDeleted(did, Collections.singletonList(Integer.valueOf(mid)));
                if (did < -1000000000000L) {
                    long chId = -did - 1000000000000L;
                    Main.removeDeleted(-chId, Collections.singletonList(Integer.valueOf(mid)));
                } else if (did < 0) {
                    long chId = -did;
                    Main.removeDeleted(-1000000000000L - chId, Collections.singletonList(Integer.valueOf(mid)));
                }
                if (Main.db != null) {
                    Main.db.purge(did, new ArrayList<>(Collections.singletonList(Integer.valueOf(mid))));
                    if (did < -1000000000000L) {
                        Main.db.purge(-did - 1000000000000L, new ArrayList<>(Collections.singletonList(Integer.valueOf(mid))));
                    }
                }
                selectedMsg.deleted = false;

                // 2. Fetch original from server
                Object curChat = getCurrentChatCompat(ca);
                boolean isChannel = (did < -1000000000000L) || (curChat != null && chatIsChannel(curChat));
                if (isChannel) {
                    long channelId = curChat != null ? gl(curChat, "id", 0L) : (-did - 1000000000000L);
                    Object req = newInst(CLS_REQ_CH_GET_MESSAGES);
                    sf(req, "channel", getInputChannelByIdCompat(MessagesController.getInstance(account), channelId));
                    addGetMsgId(req, mid);
                    sendReqCompat(ConnectionsManager.getInstance(account), req, new RespCb() {
                        @Override
                        public void run(final Object response, final Object error) {
                            AndroidUtilities.runOnUIThread(new Runnable() {
                                @Override
                                public void run() {
                                    handleCloudRestoreResponse(ca, selectedMsg, response, error, did, mid, account);
                                }
                            });
                        }
                    });
                } else {
                    Object req = newInst(CLS_REQ_MSG_GET_MESSAGES);
                    addGetMsgId(req, mid);
                    sendReqCompat(ConnectionsManager.getInstance(account), req, new RespCb() {
                        @Override
                        public void run(final Object response, final Object error) {
                            AndroidUtilities.runOnUIThread(new Runnable() {
                                @Override
                                public void run() {
                                    handleCloudRestoreResponse(ca, selectedMsg, response, error, did, mid, account);
                                }
                            });
                        }
                    });
                }
            } catch (Throwable t) {
                Main.err("restoreMessageFromCloud", new Exception(t));
            }
        }

        private static void handleCloudRestoreResponse(ChatActivity ca, MessageObject selectedMsg, Object response, Object error, long did, int mid, int account) {
            try {
                if (isInst(response, CLS_MESSAGES_MESSAGES)) {
                    ArrayList<Object> msgs = gList(response, "messages");
                    if (msgs != null && !msgs.isEmpty()) {
                        Object srvMsg = msgs.get(0);
                        if (isInst(srvMsg, CLS_TL_MESSAGE)) {
                            sf(srvMsg, "dialog_id", Long.valueOf(did));
                            ArrayList<Object> arr = new ArrayList<>();
                            arr.add(srvMsg);
                            putMessagesCompat(account, arr, false, true, false, 0, false, 0, 0);
                            setMessageOwnerCompat(selectedMsg, srvMsg);
                            selectedMsg.deleted = false;
                        }
                    }
                }
                selectedMsg.deleted = false;
                if (ca.messages != null) {
                    for (MessageObject mo : ca.messages) {
                        if (mo != null && mo.getId() == mid) {
                            mo.deleted = false;
                            if (selectedMsg.messageOwner != null) mo.messageOwner = selectedMsg.messageOwner;
                        }
                    }
                }
                Main.forceUpdateViews(account, did, Collections.singletonList(Integer.valueOf(mid)));
                BulletinFactory.of(ca).createSuccessBulletin(tr("Сообщение восстановлено из облака","Message restored from cloud")).show();
            } catch (Throwable t) {
                Main.err("handleCloudRestoreResponse", new Exception(t));
            }
        }

        private void hkNoForwardLimit() {

            Method[] declaredMethods;

            try {

                Method declaredMethod = ChatActivity.class.getDeclaredMethod("addToSelectedMessages", MessageObject.class, Boolean.TYPE, Boolean.TYPE);

                declaredMethod.setAccessible(true);

                this.hooks.add(XposedBridge.hookMethod(declaredMethod, this.nflSelector));

            } catch (Exception e) {

            }

            try {

                Method declaredMethod2 = ChatActivity.class.getDeclaredMethod("hideActionMode", new Class[0]);

                declaredMethod2.setAccessible(true);

                this.hooks.add(XposedBridge.hookMethod(declaredMethod2, new XC_MethodHook() {

                    public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {

                        HookManager.this.nflSelector.clear();

                    }

                }));

            } catch (Exception e2) {

            }

            try {

                Field fChatListViewTmp = null;
                try {
                    fChatListViewTmp = ChatActivity.class.getDeclaredField("chatListView");
                    fChatListViewTmp.setAccessible(true);
                } catch (Exception ignored) {}
                final Field fChatListView = fChatListViewTmp;

                Method declaredMethod3 = ChatActivity.class.getDeclaredMethod("startMultiselect", Integer.TYPE);

                declaredMethod3.setAccessible(true);

                this.hooks.add(XposedBridge.hookMethod(declaredMethod3, new XC_MethodHook() {

                    private Field fMultiSelListener = null;
                    private Class<?> fMultiSelCls = null;

                    public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {

                        if (Main.cfg.b("no_forward_limit", false)) {

                            try {

                                if (fChatListView == null) {

                                    return;

                                }

                                Object obj = fChatListView.get(methodHookParam.thisObject);

                                if (obj == null) {

                                    return;

                                }

                                if (fMultiSelListener == null || fMultiSelCls != obj.getClass()) {
                                    fMultiSelListener = obj.getClass().getDeclaredField("multiSelectionListener");
                                    fMultiSelListener.setAccessible(true);
                                    fMultiSelCls = obj.getClass();
                                }

                                Object obj2 = fMultiSelListener.get(obj);

                                if (obj2 == null) {

                                    return;

                                }

                                if (!HookManager.this.nflLimitHooked) {

                                    HookManager.this.nflLimitHooked = true;

                                    HookManager.this.hooks.add(XposedBridge.hookMethod(obj2.getClass().getMethod("limitReached", new Class[0]), new XC_MethodHook() {

                                        public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam2) {

                                            if (Main.cfg.b("no_forward_limit", false)) {

                                                methodHookParam2.setResult(false);

                                            }

                                        }

                                    }));

                                }

                            } catch (Exception e3) {

                            }

                        }

                    }

                }));

            } catch (Exception e3) {

            }

            try {

                for (Method method : MessagesController.class.getDeclaredMethods()) {

                    if ("deleteMessages".equals(method.getName()) && method.getParameterTypes().length >= 7) {

                        method.setAccessible(true);

                        this.hooks.add(XposedBridge.hookMethod(method, new XC_MethodHook() {

                            public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {

                                int i = 0;

                                if (Main.cfg.b("no_forward_limit", false)) {

                                    try {

                                        ArrayList arrayList = (ArrayList) methodHookParam.args[0];

                                        char c = 1;

                                        ArrayList arrayList2 = (ArrayList) methodHookParam.args[1];

                                        if (arrayList != null && arrayList.size() > 0) {

                                            arrayList2 = arrayList;

                                        }

                                        if (arrayList != null && arrayList.size() > 0) {

                                            c = 0;

                                        }

                                        if (arrayList2 != null && arrayList2.size() > 100) {

                                            while (i < arrayList2.size()) {

                                                int i2 = i + 100;

                                                methodHookParam.args[c] = new ArrayList(arrayList2.subList(i, Math.min(arrayList2.size(), i2)));

                                                if (i2 < arrayList2.size()) {

                                                    try {

                                                        ((Method) methodHookParam.method).invoke(methodHookParam.thisObject, methodHookParam.args);

                                                    } catch (Exception e4) {

                                                    }

                                                }

                                                i = i2;

                                            }

                                        }

                                    } catch (Exception e5) {

                                    }

                                }

                            }

                        }));

                        return;

                    }

                }

            } catch (Exception e4) {

            }

        }

        

        private class NflSelector extends XC_MethodHook {

            private final Map<Integer, MessageObject> msgs;
            private boolean grp = false;
            private boolean grpLast = false;
            private boolean grpEnd = false;

            private NflSelector() {

                this.msgs = new HashMap();

            }

            void clear() {

                this.msgs.clear();
                this.grp = false;
                this.grpLast = false;
                this.grpEnd = false;

            }

            public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {

                if (!Main.cfg.b("no_forward_limit", false)) {

                    return;

                }

                try {

                    MessageObject smo = methodHookParam.args != null && methodHookParam.args.length > 0 && (methodHookParam.args[0] instanceof MessageObject) ? (MessageObject) methodHookParam.args[0] : null;

                    if (smo == null) {

                        return;

                    }

                    boolean outside = methodHookParam.args.length > 1 && Boolean.TRUE.equals(methodHookParam.args[1]);

                    boolean last = methodHookParam.args.length > 2 && Boolean.TRUE.equals(methodHookParam.args[2]);

                    if (this.grp) {

                        this.grpLast = last;

                        return;

                    }

                    if (outside && last && smo.getGroupId() != 0) {

                        this.grp = true;

                    }

                    int c = 0;

                    try {

                        Object didObj = Main.gf(methodHookParam.thisObject, "dialog_id");

                        if (didObj instanceof Number && smo.getDialogId() != ((Number) didObj).longValue()) {

                            c = 1;

                        }

                    } catch (Throwable ignored) {}

                    Object gf = Main.gf(methodHookParam.thisObject, "selectedMessagesIds");

                    if (gf instanceof Object[]) {

                        Object[] objArr = (Object[]) gf;

                        if (c < objArr.length && objArr[c] instanceof SparseArray) {

                            ((SparseArray) objArr[c]).clear();

                        }

                    }

                } catch (Throwable ignored) {}

            }

            public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {

                if (!Main.cfg.b("no_forward_limit", false)) {

                    return;

                }

                try {

                    if (this.grpEnd) {

                        this.grpEnd = false;

                        return;

                    }

                    if (this.grp) {

                        if (!this.grpLast) {

                            return;

                        }

                        this.grp = false;

                        this.grpLast = false;

                        this.grpEnd = true;

                    }

                    MessageObject smo = methodHookParam.args != null && methodHookParam.args.length > 0 && (methodHookParam.args[0] instanceof MessageObject) ? (MessageObject) methodHookParam.args[0] : null;

                    if (smo == null) {

                        return;

                    }

                    int c = 0;

                    try {

                        Object didObj = Main.gf(methodHookParam.thisObject, "dialog_id");

                        if (didObj instanceof Number && smo.getDialogId() != ((Number) didObj).longValue()) {

                            c = 1;

                        }

                    } catch (Throwable ignored) {}

                    Object gf = Main.gf(methodHookParam.thisObject, "selectedMessagesIds");

                    SparseArray sparseArray;

                    if ((gf instanceof Object[]) && c < ((Object[]) gf).length && (((Object[]) gf)[c] instanceof SparseArray)) {

                        sparseArray = (SparseArray) ((Object[]) gf)[c];

                        Object cmObj = Main.gf(methodHookParam.thisObject, "chatMode");

                        boolean isScheduled = (cmObj instanceof Number) && ((Number) cmObj).intValue() == 1;

                        Object ccObj = Main.gf(methodHookParam.thisObject, "currentChat");

                        Object currentChat = isInst(ccObj, CLS_CHAT) ? ccObj : null;

                        for (int size = sparseArray.size() - 1; size >= 0; size--) {

                            int keyAt = sparseArray.keyAt(size);

                            MessageObject val = (MessageObject) sparseArray.valueAt(size);

                            Integer keyObj = Integer.valueOf(keyAt);

                            if (this.msgs.containsKey(keyObj)) {

                                if (val != null) {

                                    try {

                                        if (!val.canForwardMessage()) {

                                            Object cntObj = Main.gf(methodHookParam.thisObject, "cantForwardMessagesCount");

                                            if (cntObj instanceof Number) {

                                                Main.sf(methodHookParam.thisObject, "cantForwardMessagesCount", Integer.valueOf(Math.max(0, ((Number) cntObj).intValue() - 2)));

                                            }

                                        }

                                    } catch (Throwable ignored) {}

                                    try {

                                        if (!canDeleteMessageCompat(val, isScheduled, currentChat)) {

                                            Object cntObj = Main.gf(methodHookParam.thisObject, "cantDeleteMessagesCount");

                                            if (cntObj instanceof Number) {

                                                Main.sf(methodHookParam.thisObject, "cantDeleteMessagesCount", Integer.valueOf(Math.max(0, ((Number) cntObj).intValue() - 2)));

                                            }

                                        }

                                    } catch (Throwable ignored) {}

                                }

                                this.msgs.remove(keyObj);

                            } else {

                                this.msgs.put(keyObj, val);

                            }

                        }

                        sparseArray.clear();

                        for (Map.Entry<Integer, MessageObject> entry : this.msgs.entrySet()) {

                            sparseArray.put(entry.getKey().intValue(), entry.getValue());

                        }

                        if (this.msgs.isEmpty()) {

                            try {

                                Method declaredMethod = ChatActivity.class.getDeclaredMethod("hideActionMode", new Class[0]);

                                declaredMethod.setAccessible(true);

                                declaredMethod.invoke(methodHookParam.thisObject, new Object[0]);

                                return;

                            } catch (Exception e2) {

                                return;

                            }

                        }

                        int i = 0;

                        try {

                            Object gf2 = Main.gf(methodHookParam.thisObject, "actionsButtonsLayout");

                            if (gf2 != null) {

                                gf2.getClass().getMethod("showReplyButton", Boolean.TYPE, Boolean.TYPE).invoke(gf2, Boolean.valueOf(this.msgs.size() == 1), true);

                            } else {

                                Object gf3 = Main.gf(methodHookParam.thisObject, "replyButton");

                                if (gf3 instanceof View) {

                                    View view = (View) gf3;

                                    if (this.msgs.size() != 1) {

                                        i = 8;

                                    }

                                    view.setVisibility(i);

                                }

                            }

                        } catch (Exception e3) {

                        }

                    }

                } catch (Throwable ignored) {}

            }

        }

        private void hkMenu() {

            try {

                this.hooks.add(XposedBridge.hookMethod(ChatActivity.class.getDeclaredMethod("fillMessageMenu", MessageObject.class, ArrayList.class, ArrayList.class, ArrayList.class), new XC_MethodHook() {

                    public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {

                        try {

                            MessageObject messageObject = (MessageObject) methodHookParam.args[0];

                            ArrayList arrayList = (ArrayList) methodHookParam.args[1];

                            ArrayList arrayList2 = (ArrayList) methodHookParam.args[2];

                            ArrayList arrayList3 = (ArrayList) methodHookParam.args[3];

                            boolean hasEdits = Main.db.hasEdits(messageObject.getDialogId(), messageObject.getId()) || (messageObject.messageOwner != null && messageObject.messageOwner.edit_date != 0);

                            if (Main.cfg.b("save_edits", true) && hasEdits) {

                                arrayList2.add(0, Main.tr("История изменений", "Edit history"));

                                arrayList3.add(0, 7171);

                                try {

                                    arrayList.add(0, Integer.valueOf(resDrawable("menu_premium_clock")));

                                } catch (Exception e) {

                                    arrayList.add(0, 0);

                                }

                            }

                            boolean isOnce = false;

                            try {

                                isOnce = messageObject.isSecret() || messageObject.isSecretMedia() || messageObject.isVoiceOnce() || messageObject.isRoundOnce();

                            } catch (Throwable ignored) {}

                            if ((Main.cfg.factive("ghost_no_read", 1) || isOnce) && !messageObject.isOut()) {

                                arrayList2.add(0, Main.tr("Отметить прочитанным", "Mark as read"));

                                arrayList3.add(0, Integer.valueOf(7272));

                                try {

                                    arrayList.add(0, Integer.valueOf(resDrawable("msg_markread")));

                                } catch (Throwable e2) {

                                    arrayList.add(0, 0);

                                }

                            }

                            if (Main.cfg.b("keep_once", false) && isOnce) {

                                try {

                                    arrayList2.add(Main.tr("Переслать", "Forward"));

                                    arrayList3.add(Integer.valueOf(2));

                                    arrayList.add(Integer.valueOf(resDrawable("msg_forward")));

                                    arrayList2.add(Main.tr("Сохранить в галерею", "Save to gallery"));

                                    arrayList3.add(Integer.valueOf(4));

                                    arrayList.add(Integer.valueOf(resDrawable("msg_gallery")));

                                } catch (Throwable ignored) {}

                            }

                        } catch (Exception e3) {

                        }

                    }

                }));

            } catch (Exception e) {

            }

        }

        private void hkOpt() {

            try {

                Field fSelTmp = null;
                try {
                    fSelTmp = ChatActivity.class.getDeclaredField("selectedObject");
                    fSelTmp.setAccessible(true);
                } catch (Exception ignore) {}
                final Field fSelectedObject = fSelTmp;

                this.hooks.add(XposedBridge.hookMethod(ChatActivity.class.getDeclaredMethod("processSelectedOption", Integer.TYPE), new XC_MethodHook() {

                    @Override

                    public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {

                        try {

                            int opt = ((Integer) methodHookParam.args[0]).intValue();

                            if (opt == 7171 || opt == 7272) {

                                MessageObject mo = null;

                                if (fSelectedObject != null) {
                                    try {
                                        mo = (MessageObject) fSelectedObject.get(methodHookParam.thisObject);
                                    } catch (Exception ignore) {}
                                }

                                if (mo != null) {

                                    if (opt == 7171 && methodHookParam.thisObject instanceof BaseFragment) {

                                        ((BaseFragment) methodHookParam.thisObject).presentFragment(MessageHistoryFragment.newInstance(mo.getDialogId(), mo.getId()));

                                        methodHookParam.setResult(null);

                                    } else if (opt == 7272) {

                                        Main.sendReadContentForMessage(mo.getDialogId(), mo.getId());

                                        methodHookParam.setResult(null);

                                    }

                                }

                            }

                        } catch (Throwable ignore) {}

                    }

                }));

            } catch (Exception ignore) {}

        }

        

        public static void settingsToast(final String str) {

            try {

                if (settingsErrored) {

                    return;

                }

                settingsErrored = true;

                Main.ui(new Runnable() {

                    @Override // java.lang.Runnable

                    public final void run() {

                        HookManager.lambda$settingsToast$5(str);

                    }

                });

            } catch (Exception e) {

            }

        }

        static void lambda$settingsToast$5(String str) {

            try {

                Toast.makeText(ApplicationLoader.applicationContext, str, 1).show();

            } catch (Exception e) {

            }

        }

        private void hkSettingsEntry() {

            Field uitemField = null;

            Method method = null;

            try {

                uitemField = UItem.class.getField("id");

            } catch (Exception e) {

            }

            Field field = null;

            if (uitemField == null) {

                try {

                    field = UItem.class.getDeclaredField("id");

                    field.setAccessible(true);

                } catch (Exception e2) {

                    Main.err("hkSetE", e2);

                    settingsToast("MX settings entry: install error (" + e2.getMessage() + ")");

                    return;

                }

            } else {

                field = uitemField;

            }

            final Field finalField = field;

            try {

                int i = 0;

                Method declaredMethod = SettingsActivity.class.getDeclaredMethod("fillItems", ArrayList.class, Class.forName("org.telegram.ui.Components.UniversalAdapter"));

                declaredMethod.setAccessible(true);

                this.hooks.add(XposedBridge.hookMethod(declaredMethod, new XC_MethodHook() {

                    public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {

                        try {

                            HookManager.injectSettingsEntry((ArrayList) methodHookParam.args[0], finalField);

                        } catch (Exception e3) {

                            HookManager.settingsToast("MX settings entry: inject error (" + e3.getMessage() + ")");

                        }

                    }

                }));

                Method[] declaredMethods = SettingsActivity.class.getDeclaredMethods();

                int length = declaredMethods.length;

                while (true) {

                    if (i >= length) {

                        break;

                    }

                    Method method2 = declaredMethods[i];

                    if ("onClick".equals(method2.getName()) && method2.getParameterTypes().length == 5) {

                        method = method2;

                        break;

                    }

                    i++;

                }

                if (method == null) {

                    settingsToast("MX settings entry: onClick not found");

                    return;

                }

                method.setAccessible(true);

                this.hooks.add(XposedBridge.hookMethod(method, new XC_MethodHook() {

                    public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {

                        try {

                            Object obj = methodHookParam.args[0];

                            if (obj != null && finalField.getInt(obj) == HookManager.SETTINGS_ENTRY_ID) {

                                methodHookParam.setResult((Object) null);

                                HookManager.openPluginSettings((BaseFragment) methodHookParam.thisObject);

                            }

                        } catch (Exception e3) {

                            Main.err("hkSetC", e3);

                        }

                    }

                }));

            } catch (Exception e3) {

                settingsToast("MX settings entry: fillItems not found (" + e3.getMessage() + ")");

            }

        }

        

        public static void injectSettingsEntry(ArrayList<Object> arrayList, Field field) {

            Object makeSettingsCell;

            if (arrayList == null) {

                return;

            }

            try {

                SharedPreferences prefs = ApplicationLoader.applicationContext.getSharedPreferences(Main.PREFS, 0);

                if (!prefs.getBoolean("show_in_settings", true)) {

                    for (int i2 = 0; i2 < arrayList.size(); i2++) {

                        Object obj = arrayList.get(i2);

                        if (obj != null && field.getInt(obj) == SETTINGS_ENTRY_ID) {

                            arrayList.remove(i2);

                            return;

                        }

                    }

                    return;

                }

                if (arrayList.isEmpty()) {

                    return;

                }

                int i = -1;

                for (int i22 = 0; i22 < arrayList.size(); i22++) {

                    Object obj2 = arrayList.get(i22);

                    if (obj2 != null) {

                        try {

                            int i3 = field.getInt(obj2);

                            if (i3 == SETTINGS_ENTRY_ID) {

                                return;

                            }

                            if (i3 == -1 && i < 0) {

                                i = i22;

                            }

                        } catch (Exception e) {

                        }

                    }

                }

                if (i >= 0 && (makeSettingsCell = makeSettingsCell()) != null) {

                    arrayList.add(i + 1, makeSettingsCell);

                }

            } catch (Exception e2) {

            }

        }

        private static Object makeSettingsCell() {

            int i;

            try {

                Method declaredMethod = Class.forName("org.telegram.ui.SettingsActivity$SettingCell$Factory").getDeclaredMethod("of", Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, CharSequence.class);

                declaredMethod.setAccessible(true);

                try {

                    i = CLS_R_DRAWABLE.getField("msg_send").getInt(null);

                } catch (Exception e) {

                    try {

                        i = CLS_R_DRAWABLE.getField("msg_plugins").getInt(null);

                    } catch (Exception e2) {

                        try {

                            i = CLS_R_DRAWABLE.getField("msg_fave").getInt(null);

                        } catch (Exception e3) {

                            i = 0;

                        }

                    }

                }

                return declaredMethod.invoke(null, Integer.valueOf((int) SETTINGS_ENTRY_ID), -4826625, -10388225, Integer.valueOf(i), "ExteraMax");

            } catch (Exception e3) {

                return null;

            }

        }

        

        public static void openPluginSettings(BaseFragment baseFragmentParam) {

            BaseFragment baseFragment = baseFragmentParam;

            Object obj;

            if (baseFragment == null) {

                try {

                    baseFragment = LaunchActivity.getLastFragment();

                    if (!(baseFragment instanceof BaseFragment)) {

                        return;

                    }

                    BaseFragment baseFragment2 = baseFragment;

                } catch (Exception e) {

                    Main.err("openPS", e);

                    return;

                }

            }

            final BaseFragment finalFragment = baseFragment;

            Object invoke;

            Object invoke2;

            try {

                invoke = Class.forName("com.exteragram.messenger.plugins.PluginsController").getMethod("getInstance", new Class[0]).invoke(null, new Object[0]);

                invoke2 = invoke.getClass().getMethod("getPlugins", new Class[0]).invoke(invoke, new Object[0]);

            } catch (Exception ex) {

                return;

            }

            if ((invoke2 instanceof Map) && (obj = ((Map) invoke2).get("ExteraMax")) != null) {

                BaseFragment baseFragment3;

                try {

                    baseFragment3 = (BaseFragment) Class.forName("com.exteragram.messenger.plugins.ui.PluginSettingsActivity").getConstructor(Class.forName("com.exteragram.messenger.plugins.Plugin")).newInstance(obj);

                } catch (Exception ex2) {

                    return;

                }

                Main.ui(new Runnable() {

                    @Override // java.lang.Runnable

                    public final void run() {

                        HookManager.lambda$openPluginSettings$6(finalFragment, baseFragment3);

                    }

                });

            }

        }

        static void lambda$openPluginSettings$6(BaseFragment baseFragment, BaseFragment baseFragment2) {

            try {

                baseFragment.presentFragment(baseFragment2);

            } catch (Exception e) {

                Main.err("openPS2", e);

            }

        }

        

        public void showEditHistory(long j, int i) {

            final List<VaultDb.EditItem> edits;

            if (Main.db == null || (edits = Main.db.getEdits(j, i)) == null || edits.isEmpty()) {

                return;

            }

            final SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd.MM.yy HH:mm:ss", Locale.getDefault());

            Main.ui(new Runnable() {

                @Override // java.lang.Runnable

                public final void run() {

                    HookManager.lambda$showEditHistory$7(edits, simpleDateFormat);

                }

            });

        }

        static void lambda$showEditHistory$7(List list, SimpleDateFormat simpleDateFormat) {
            try {
                BaseFragment lastFrag = LaunchActivity.getLastFragment();
                Activity parentActivity = lastFrag != null ? lastFrag.getParentActivity() : null;
                if (parentActivity == null) return;

                M3Palette pal = M3Palette.resolve(parentActivity);
                int dp4 = AndroidUtilities.dp(4.0f);
                int dp8 = AndroidUtilities.dp(8.0f);
                int dp12 = AndroidUtilities.dp(12.0f);
                int dp16 = AndroidUtilities.dp(16.0f);
                int dp20 = AndroidUtilities.dp(20.0f);

                LinearLayout rootSheet = new LinearLayout(parentActivity);
                rootSheet.setOrientation(LinearLayout.VERTICAL);
                rootSheet.setBackground(Main.createM3Shape(pal.surface, 28, 0, 0));

                // M3 drag handle
                View handle = new View(parentActivity);
                handle.setBackground(Main.createM3Shape(pal.outlineVariant, 999, 999, 0));
                LinearLayout.LayoutParams handleLp = new LinearLayout.LayoutParams(AndroidUtilities.dp(36), AndroidUtilities.dp(4));
                handleLp.gravity = Gravity.CENTER_HORIZONTAL;
                handleLp.topMargin = dp12;
                handleLp.bottomMargin = dp8;
                rootSheet.addView(handle, handleLp);

                // Seamless M3 header with title + version count capsule
                LinearLayout headerRow = new LinearLayout(parentActivity);
                headerRow.setOrientation(LinearLayout.HORIZONTAL);
                headerRow.setGravity(Gravity.CENTER_VERTICAL);
                headerRow.setPadding(dp20, dp8, dp20, dp12);

                TextView titleView = new TextView(parentActivity);
                titleView.setText(Main.tr("История изменений", "Edit history"));
                titleView.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 19.0f);
                titleView.setTypeface(AndroidUtilities.getTypeface("fonts/rmedium.ttf"));
                titleView.setTextColor(pal.onSurface);
                headerRow.addView(titleView, new LinearLayout.LayoutParams(0, -2, 1.0f));

                TextView countBadge = new TextView(parentActivity);
                countBadge.setText(String.valueOf(list.size()));
                countBadge.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 13.0f);
                countBadge.setTypeface(AndroidUtilities.getTypeface("fonts/rmedium.ttf"));
                countBadge.setTextColor(pal.onPrimaryContainer);
                countBadge.setBackground(Main.createM3Shape(pal.primaryContainer, 999, 999, 0));
                countBadge.setPadding(dp12, dp4, dp12, dp4);
                headerRow.addView(countBadge, new LinearLayout.LayoutParams(-2, -2));

                rootSheet.addView(headerRow, new LinearLayout.LayoutParams(-1, -2));

                ScrollView scrollView = new ScrollView(parentActivity);
                scrollView.setFillViewport(true);
                scrollView.setClipToPadding(false);

                LinearLayout listLayout = new LinearLayout(parentActivity);
                listLayout.setOrientation(LinearLayout.VERTICAL);
                listLayout.setPadding(dp16, dp4, dp16, AndroidUtilities.dp(24) + Main.getNavBarInset(parentActivity));

                for (int i9 = 0; i9 < list.size(); i9++) {
                    VaultDb.EditItem editItem = (VaultDb.EditItem) list.get(i9);
                    boolean isOrig = editItem.ver == 0;

                    LinearLayout card = new LinearLayout(parentActivity);
                    card.setOrientation(LinearLayout.VERTICAL);
                    card.setBackground(Main.createM3Shape(isOrig ? pal.primaryContainer : pal.surfaceContainer, 20, 20, 0));
                    card.setElevation(0f);
                    card.setPadding(dp16, dp12, dp16, dp12);

                    LinearLayout.LayoutParams cardLp = new LinearLayout.LayoutParams(-1, -2);
                    cardLp.bottomMargin = dp8;

                    String metaText = isOrig ? Main.tr("Оригинал", "Original") : ("v" + editItem.ver);
                    if (editItem.ts > 0) {
                        metaText = metaText + "  ·  " + simpleDateFormat.format(new Date(editItem.ts));
                    }

                    TextView metaTv = new TextView(parentActivity);
                    metaTv.setText(metaText);
                    metaTv.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 12.0f);
                    metaTv.setTypeface(AndroidUtilities.getTypeface("fonts/rmedium.ttf"));
                    metaTv.setTextColor(isOrig ? pal.onPrimaryContainer : pal.onSurfaceVariant);
                    metaTv.setPadding(0, 0, 0, dp4);
                    card.addView(metaTv, new LinearLayout.LayoutParams(-1, -2));

                    TextView bodyTv = new TextView(parentActivity);
                    String bodyStr = (editItem.text != null && !editItem.text.isEmpty()) ? editItem.text : "[no text]";
                    bodyTv.setText(bodyStr);
                    bodyTv.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 15.0f);
                    bodyTv.setTextColor(isOrig ? pal.onPrimaryContainer : pal.onSurface);
                    bodyTv.setLineSpacing(0.0f, 1.18f);
                    card.addView(bodyTv, new LinearLayout.LayoutParams(-1, -2));

                    listLayout.addView(card, cardLp);
                }

                scrollView.addView(listLayout, new FrameLayout.LayoutParams(-1, -2));
                rootSheet.addView(scrollView, new LinearLayout.LayoutParams(-1, 0, 1.0f));

                try {
                    Class<?> cls = Class.forName("org.telegram.ui.ActionBar.BottomSheet$Builder");
                    Object newInstance = cls.getConstructor(Context.class).newInstance(parentActivity);
                    cls.getMethod("setCustomView", View.class).invoke(newInstance, rootSheet);
                    Object sheet = cls.getMethod("create", new Class[0]).invoke(newInstance, new Object[0]);
                    rootSheet.setMinimumHeight(Math.min((int) (AndroidUtilities.displaySize.y * 0.65f), AndroidUtilities.dp(400.0f)));
                    sheet.getClass().getMethod("show", new Class[0]).invoke(sheet, new Object[0]);
                } catch (Exception e) {
                    org.telegram.ui.ActionBar.AlertDialog.Builder fallback = new org.telegram.ui.ActionBar.AlertDialog.Builder(parentActivity);
                    fallback.setView(rootSheet);
                    fallback.setPositiveButton("OK", null);
                    org.telegram.ui.ActionBar.AlertDialog dlg = fallback.create();
                    dlg.show();
                    Main.styleAlertDialogButtonsM3(dlg, pal, false);
                }
            } catch (Exception e2) {
                Main.err("editHistory", e2);
            }
        }

        private void hkOutgoingParams() {

            Method[] declaredMethods;

            Class<?> clsBqTmp = null;
            try {
                clsBqTmp = Class.forName("org.telegram.tgnet.TLRPC$TL_messageEntityBlockquote");
            } catch (Throwable ignored) {}
            final Class<?> clsBlockquote = clsBqTmp;

            try {

                for (Method method : SendMessagesHelper.class.getDeclaredMethods()) {

                    if ("sendMessage".equals(method.getName())) {

                        Class<?>[] parameterTypes = method.getParameterTypes();

                        if (parameterTypes.length == 1 && parameterTypes[0].getSimpleName().contains("SendMessageParams")) {

                            this.hooks.add(XposedBridge.hookMethod(method, new XC_MethodHook() {

                                

                                

                                

                                

                                

                                

                                

                                

                                

                                

                                

                                

                                

                                public void beforeHookedMethod(de.robv.android.xposed.XC_MethodHook.MethodHookParam methodHookParam) {

                                    try {

                                        Object obj = methodHookParam.args[0];

                                        if (obj != null && Main.db != null && !Main.deletedStore.isEmpty()) {

                                            Object replyToMsg = Main.gf(obj, "replyToMsg");

                                            Object replyQuote = Main.gf(obj, "replyQuote");

                                            Object replyToTopMsg = Main.gf(obj, "replyToTopMsg");

                                            MessageObject msgObj = replyToMsg instanceof MessageObject ? (MessageObject) replyToMsg : null;

                                            long dialogId = 0;

                                            int msgId = 0;

                                            if (msgObj != null) {

                                                dialogId = msgObj.getDialogId();

                                                msgId = msgObj.getId();

                                            } else if (replyQuote != null) {

                                                Object quoteMsg = Main.gf(replyQuote, "message");

                                                if (quoteMsg instanceof MessageObject) {

                                                    MessageObject qm = (MessageObject) quoteMsg;

                                                    dialogId = qm.getDialogId();

                                                    msgId = qm.getId();

                                                    msgObj = qm;

                                                }

                                            }

                                            if (dialogId != 0 && msgId != 0 && Main.db.isRem(dialogId, msgId)) {

                                                long senderId = msgObj != null ? msgObj.getSenderId() : 0;

                                                String senderName = "";

                                                if (senderId != 0) {

                                                    try {

                                                        Object user = getUserCompat(MessagesController.getInstance(UserConfig.selectedAccount), senderId);

                                                        if (user != null) {

                                                            Object fn = Main.gf(user, "first_name");

                                                            Object ln = Main.gf(user, "last_name");

                                                            senderName = ((fn instanceof String ? (String) fn : "") + " " + (ln instanceof String ? (String) ln : "")).trim();

                                                            if (senderName.isEmpty()) senderName = "Unknown";

                                                        }

                                                    } catch (Exception e) {

                                                    }

                                                }

                                                String origText = (msgObj != null && msgObj.messageOwner != null && msgObj.messageOwner.message != null) ? msgObj.messageOwner.message : "";

                                                String combined = senderName + "\n" + origText + "\n";

                                                String field = "message";

                                                if (Main.gf(obj, "photo") == null && Main.gf(obj, "document") == null && Main.gf(obj, "path") == null) {

                                                    field = "message";

                                                }

                                                String existing = Main.gf(obj, field) instanceof String ? (String) Main.gf(obj, field) : "";

                                                StringBuilder sb = new StringBuilder().append(combined);

                                                if (existing != null) {

                                                    sb.append(existing);

                                                }

                                                Main.sf(obj, field, sb.toString());

                                                ArrayList entities = new ArrayList();

                                                try {

                                                    if (clsBlockquote != null) {

                                                        Object blockquote = clsBlockquote.newInstance();

                                                        Main.sf(blockquote, "offset", 0);

                                                        Main.sf(blockquote, "length", Integer.valueOf(Math.max(0, combined.length() - 1)));

                                                        Main.sf(blockquote, "collapsed", true);

                                                        entities.add(blockquote);

                                                    }

                                                } catch (Exception e2) {

                                                }

                                                if (dialogId != 0 && Main.db.isRem(dialogId, msgId)) {

                                                    try {

                                                        ArrayList<Integer> mids = new ArrayList<>();

                                                    mids.add(msgId);

                                                    Main.db.markRemAsync(dialogId, mids, null, null);

                                                    } catch (Exception e3) {

                                                    }

                                                }

                                                Object existingEntities = Main.gf(obj, "entities");

                                                if (existingEntities instanceof ArrayList) {

                                                    int shift = combined.length();

                                                    for (Object entObj : (ArrayList) existingEntities) {

                                                        if (isInst(entObj, CLS_MESSAGE_ENTITY)) {

                                                            try {
                                                                TLObject origTl = (TLObject) entObj;
                                                                SerializedData sd = new SerializedData(origTl.getObjectSize());
                                                                origTl.serializeToStream(sd);
                                                                byte[] raw = sd.toByteArray();
                                                                sd.cleanup();
                                                                SerializedData rd = new SerializedData(raw);
                                                                Object cloned = deserializeEntCompat(rd, rd.readInt32(false));
                                                                rd.cleanup();
                                                                if (cloned != null) {
                                                                    sf(cloned, "offset", Integer.valueOf(gi(cloned, "offset", 0) + shift));
                                                                    entities.add(cloned);
                                                                    continue;
                                                                }
                                                            } catch (Throwable ignored) {}

                                                            sf(entObj, "offset", Integer.valueOf(gi(entObj, "offset", 0) + shift));
                                                            entities.add(entObj);

                                                        } else if (entObj != null) {

                                                            entities.add(entObj);

                                                        }

                                                    }

                                                }

                                                Main.sf(obj, "entities", entities);

                                                Main.sf(obj, "replyToMsg", replyToTopMsg);

                                                Main.sf(obj, "replyToTopMsg", replyToTopMsg);

                                                Main.sf(obj, "replyQuote", null);

                                            }

                                        }

                                        if (obj != null && Main.cfg != null) {

                                            int sm = Main.cfg.mode("silent_send", 0);

                                            if (sm == 1 || (sm == 2 && Main.cfg.isGhost())) {

                                                Main.sf(obj, "notify", Boolean.FALSE);

                                            }

                                            if (Main.cfg.b("fake_premium", false)) {

                                                try {

                                                    Object entsObj = Main.gf(obj, "entities");

                                                    if (entsObj instanceof ArrayList) {

                                                        ArrayList ents = (ArrayList) entsObj;

                                                        boolean hasCe = false;

                                                        for (int ei = 0; ei < ents.size(); ei++) {

                                                            if (isInst(ents.get(ei), CLS_ENTITY_CUSTOM_EMOJI)) {

                                                                hasCe = true;

                                                                break;

                                                            }

                                                        }

                                                        if (hasCe) {

                                                            HashSet<Long> gids = new HashSet<>();

                                                            try {

                                                                Object peerObj = Main.gf(obj, "peer");

                                                                long peerVal = peerObj instanceof Number ? ((Number) peerObj).longValue() : 0L;

                                                                if (peerVal < 0) {

                                                                    int acc = UserConfig.selectedAccount;

                                                                    Object cf = getChatFullCompat(MessagesController.getInstance(acc), -peerVal);
                                                                    Object emojiSet = cf != null ? gf(cf, "emojiset") : null;
                                                                    if (emojiSet != null) {
                                                                        Object ss = getGroupStickerSetCompat(acc, emojiSet);
                                                                        ArrayList<Object> docs = ss != null ? gList(ss, "documents") : null;
                                                                        if (docs != null) {
                                                                            for (int di = 0; di < docs.size(); di++) {
                                                                                Object d = docs.get(di);
                                                                                if (d != null) gids.add(Long.valueOf(gl(d, "id", 0L)));
                                                                            }
                                                                        }
                                                                    }

                                                                }

                                                            } catch (Throwable ignored) {}

                                                            for (int ei = 0; ei < ents.size(); ei++) {

                                                                Object eItem = ents.get(ei);

                                                                if (isInst(eItem, CLS_ENTITY_CUSTOM_EMOJI)) {
                                                                    long docId = gl(eItem, "document_id", 0L);
                                                                    if (!gids.contains(Long.valueOf(docId))) {
                                                                        Object ue = newInst(CLS_ENTITY_TEXT_URL);
                                                                        if (ue != null) {
                                                                            sf(ue, "offset", Integer.valueOf(gi(eItem, "offset", 0)));
                                                                            sf(ue, "length", Integer.valueOf(gi(eItem, "length", 0)));
                                                                            sf(ue, "url", "tg://emoji?id=" + docId);
                                                                            ents.set(ei, ue);
                                                                        }
                                                                    }
                                                                }

                                                            }

                                                        }

                                                    }

                                                } catch (Throwable ignored) {}

                                            }

                                        }

                                    } catch (Exception e4) {

                                        Main.err("hkOutP", e4);

                                    }

                                }

                            }));

                            return;

                        }

                    }

                }

            } catch (Exception e) {

                Main.err("hkOut", e);

            }

        }

        private void hkSendCancel() {

            try {

                for (Method method : SendMessagesHelper.class.getDeclaredMethods()) {

                    if ("cancelSendingMessage".equals(method.getName())) {

                        Class<?>[] pt = method.getParameterTypes();

                        if (pt.length == 1 && pt[0] == MessageObject.class) {

                            method.setAccessible(true);

                            this.hooks.add(XposedBridge.hookMethod(method, new XC_MethodHook() {

                                @Override

                                public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {

                                    try {

                                        if (Main.deletedStore.isEmpty() || methodHookParam.args == null || methodHookParam.args.length == 0) {

                                            return;

                                        }

                                        Object arg0 = methodHookParam.args[0];

                                        if (!(arg0 instanceof MessageObject)) {

                                            return;

                                        }

                                        MessageObject mo = (MessageObject) arg0;

                                        long did = mo.getDialogId();

                                        int mid = mo.getId();

                                        if (Main.isDeletedMsg(did, mid)) {

                                            Main.removeDeleted(did, Collections.singletonList(Integer.valueOf(mid)));

                                        }

                                    } catch (Throwable ignored) {}

                                }

                            }));

                        }

                    }

                }

            } catch (Throwable e) {

                Main.err("hkSendCancel", new Exception(e));

            }

        }

        private void hkSchedNoRedirect() {

            try {

                for (Method method : ChatActivity.class.getDeclaredMethods()) {

                    if ("openScheduledMessages".equals(method.getName()) && method.getParameterTypes().length == 2) {

                        method.setAccessible(true);

                        this.hooks.add(XposedBridge.hookMethod(method, new XC_MethodHook() {

                            @Override

                            public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {

                                try {

                                    if (methodHookParam.args == null || methodHookParam.args.length != 2) {

                                        return;

                                    }

                                    int cnt = methodHookParam.args[0] instanceof Number ? ((Number) methodHookParam.args[0]).intValue() : 0;

                                    if (cnt != 0 && Main.cfg != null && Main.cfg.isGhost() && Main.cfg.b("use_scheduled", false)) {

                                        methodHookParam.setResult(null);

                                    }

                                } catch (Throwable ignored) {}

                            }

                        }));

                    }

                }

            } catch (Throwable e) {

                Main.err("hkSched", new Exception(e));

            }

        }

        private boolean isOutMessage(long j, int i) {

            MessageObject findMessageInChat = Main.findMessageInChat(j, i);

            if (findMessageInChat != null) {

                return findMessageInChat.isOut();

            }

            MessageObject findMessageInController = Main.findMessageInController(i);

            if (findMessageInController != null) {

                return findMessageInController.isOut();

            }

            return false;

        }

        

        public long getCurrentDialogId() {

            try {

                BaseFragment lastFragment = LaunchActivity.getLastFragment();

                if (lastFragment instanceof ChatActivity) {

                    Field declaredField = ChatActivity.class.getDeclaredField("dialog_id");

                    declaredField.setAccessible(true);

                    return declaredField.getLong(lastFragment);

                }

                return 0L;

            } catch (Exception e) {

                return 0L;

            }

        }

        

        public long getReqPeerId(Object obj) {

            long longValue;

            try {

                Object gf = Main.gf(obj, "peer");

                if (isInst(gf, CLS_PEER)) {

                    return Main.peer2did(gf);

                }

                Object gf2 = Main.gf(gf, "user_id");

                Object gf3 = Main.gf(gf, "chat_id");

                Object gf4 = Main.gf(gf, "channel_id");

                if (gf2 instanceof Number) {

                    return ((Number) gf2).longValue();

                }

                if (gf3 instanceof Number) {

                    longValue = ((Number) gf3).longValue();

                } else if (!(gf4 instanceof Number)) {

                    return 0L;

                } else {

                    longValue = ((Number) gf4).longValue();

                }

                return -longValue;

            } catch (Exception e) {

                return 0L;

            }

        }

        

        public int getReqMsgId(Object obj) {

            try {

                Object gf = Main.gf(obj, "msg_id");

                if (gf instanceof Number) {

                    return ((Number) gf).intValue();

                }

                return 0;

            } catch (Exception e) {

                return 0;

            }

        }

        private Map<Integer, String> collectDeletedData(long j, ArrayList<Integer> arrayList) {

            HashMap hashMap = new HashMap();

            try {

                BaseFragment lastFragment = LaunchActivity.getLastFragment();

                if (lastFragment instanceof ChatActivity) {

                    Field declaredField = ChatActivity.class.getDeclaredField("messages");

                    declaredField.setAccessible(true);

                    Object obj = declaredField.get(lastFragment);

                    if (obj instanceof ArrayList) {

                        Iterator it = ((ArrayList) obj).iterator();

                        while (it.hasNext()) {

                            Object next = it.next();

                            if (next instanceof MessageObject) {

                                MessageObject messageObject = (MessageObject) next;

                                if (messageObject.getDialogId() == j && arrayList.contains(Integer.valueOf(messageObject.getId()))) {

                                    hashMap.put(Integer.valueOf(messageObject.getId()), extractText(messageObject));

                                }

                            }

                        }

                    }

                }

            } catch (Exception e) {

            }

            try {

                Object gf = Main.gf(MessagesController.getInstance(UserConfig.selectedAccount), "dialogMessagesByIds");

                if (gf != null) {

                    Iterator<Integer> it2 = arrayList.iterator();

                    while (it2.hasNext()) {

                        int intValue = it2.next().intValue();

                        if (!hashMap.containsKey(Integer.valueOf(intValue))) {

                            Object mapGet = Main.mapGet(gf, intValue);

                            if (mapGet instanceof MessageObject) {

                                hashMap.put(Integer.valueOf(intValue), extractText((MessageObject) mapGet));

                            }

                        }

                    }

                }

            } catch (Exception e2) {

            }

            return hashMap;

        }

        private void hkFlag() {

            try {

                this.hooks.add(XposedBridge.hookMethod(FlagSecureReason.class.getDeclaredMethod("attach", new Class[0]), new XC_MethodHook() {

                    public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {

                        try {

                            if (Main.cfg.b("allow_screenshots", false)) {

                                methodHookParam.setResult((Object) null);

                            }

                        } catch (Exception ignored) {

                        }

                    }

                }));

            } catch (Throwable ignored) {

            }

            try {

                Class<?> wmClass = Class.forName("android.view.WindowManagerImpl");

                this.hooks.add(XposedBridge.hookMethod(wmClass.getDeclaredMethod("addView", View.class, ViewGroup.LayoutParams.class), new XC_MethodHook() {

                    public void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {

                        try {

                            if (Main.cfg.b("allow_screenshots", false) && param.args[1] instanceof WindowManager.LayoutParams) {

                                ((WindowManager.LayoutParams) param.args[1]).flags &= ~8192;

                            }

                        } catch (Exception ignored) {}

                    }

                }));

            } catch (Throwable ignored) {

            }

            try {

                this.hooks.add(XposedBridge.hookMethod(Window.class.getDeclaredMethod("setFlags", Integer.TYPE, Integer.TYPE), new XC_MethodHook() {

                    public void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {

                        try {

                            if (Main.cfg.b("allow_screenshots", false)) {

                                int mask = ((Integer) param.args[1]).intValue();

                                if ((mask & 8192) != 0) {

                                    int flags = ((Integer) param.args[0]).intValue();

                                    param.args[0] = Integer.valueOf(flags & ~8192);

                                }

                            }

                        } catch (Exception ignored) {

                        }

                    }

                }));

            } catch (Throwable ignored) {

            }

            try {

                this.hooks.add(XposedBridge.hookMethod(Window.class.getDeclaredMethod("addFlags", Integer.TYPE), new XC_MethodHook() {

                    public void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {

                        try {

                            if (Main.cfg.b("allow_screenshots", false)) {

                                int flags = ((Integer) param.args[0]).intValue();

                                if ((flags & 8192) != 0) {

                                    param.args[0] = Integer.valueOf(flags & ~8192);

                                }

                            }

                        } catch (Exception ignored) {

                        }

                    }

                }));

            } catch (Throwable ignored) {

            }

        }

        private void hkPrem() {

            try {

                this.hooks.add(XposedBridge.hookMethod(UserConfig.class.getDeclaredMethod("isPremium", new Class[0]), new XC_MethodHook() {

                    public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {

                        if (!Main.cfg.b("fake_premium", false)) {

                            return;

                        }

                        try {

                            UserConfig userConfig = (UserConfig) methodHookParam.thisObject;

                            if (userConfig != null && userConfig.isClientActivated()) {

                                methodHookParam.setResult(true);

                            }

                        } catch (Exception e) {

                        }

                    }

                }));

            } catch (Exception e) {

            }

            try {

                this.hooks.add(XposedBridge.hookMethod(UserConfig.class.getDeclaredMethod("getCurrentUser", new Class[0]), new XC_MethodHook() {

                    public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {

                        if (!Main.cfg.b("fake_premium", false)) {

                            return;

                        }

                        try {

                            Object result = methodHookParam.getResult();

                            if (!isInst(result, CLS_USER)) {

                                return;

                            }

                            Object u = result;

                            if (gb(u, "premium", false)) {

                                return;

                            }

                            UserConfig uc = (UserConfig) methodHookParam.thisObject;

                            if (uc != null && gl(u, "id", 0L) == uc.getClientUserId()) {

                                Main.setPremium(u, true);

                            }

                        } catch (Exception e3) {

                        }

                    }

                }));

            } catch (Exception e3) {

            }

            try {

                this.hooks.add(XposedBridge.hookMethod(UserConfig.class.getDeclaredMethod("setCurrentUser", CLS_USER), new XC_MethodHook() {

                    public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {

                        if (!Main.cfg.b("fake_premium", false)) {

                            return;

                        }

                        try {

                            Object obj = methodHookParam.args[0];

                            if (!isInst(obj, CLS_USER)) {

                                return;

                            }

                            Object u = obj;

                            if (gb(u, "premium", false)) {

                                return;

                            }

                            UserConfig uc = (UserConfig) methodHookParam.thisObject;

                            if (uc != null && gl(u, "id", 0L) == uc.getClientUserId()) {

                                Main.setPremium(u, true);

                            }

                        } catch (Exception e4) {

                        }

                    }

                }));

            } catch (Exception e4) {

            }

            try {

                for (Method method : MessagesController.class.getDeclaredMethods()) {

                    if ("putUser".equals(method.getName()) && method.getParameterTypes().length == 2) {

                        this.hooks.add(XposedBridge.hookMethod(method, new XC_MethodHook() {

                            public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {

                                if (!Main.cfg.b("fake_premium", false)) {

                                    return;

                                }

                                try {

                                    Object obj = methodHookParam.args[0];

                                    if (!isInst(obj, CLS_USER)) {

                                        return;

                                    }

                                    Object u = obj;

                                    if (gb(u, "premium", false)) {

                                        return;

                                    }

                                    MessagesController mc = (MessagesController) methodHookParam.thisObject;

                                    if (mc != null && gl(u, "id", 0L) == mc.getUserConfig().getClientUserId()) {

                                        Main.setPremium(u, true);

                                    }

                                } catch (Exception e5) {

                                }

                            }

                        }));

                        return;

                    }

                }

            } catch (Exception e5) {

            }

        }

        private void hkOnce() {

            try {

                this.hooks.add(XposedBridge.hookMethod(ChatActivity.class.getDeclaredMethod("sendSecretMediaDelete", MessageObject.class), new XC_MethodHook() {

                    public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {

                        if (Main.cfg.b("keep_once", false)) {

                            methodHookParam.setResult((Object) null);

                        }

                    }

                }));

            } catch (Exception e) {

            }

            try {

                this.hooks.add(XposedBridge.hookMethod(ChatActivity.class.getDeclaredMethod("sendSecretMessageRead", MessageObject.class, Boolean.TYPE), new XC_MethodHook() {

                    public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {

                        if (Main.cfg.b("keep_once", false)) {

                            methodHookParam.setResult((Object) null);

                        }

                    }

                }));

            } catch (Exception e2) {

            }

            try {

                this.hooks.add(XposedBridge.hookMethod(SecretVoicePlayer.class.getDeclaredMethod("dismiss", new Class[0]), new XC_MethodHook() {

                    public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {

                        if (Main.cfg.b("keep_once", false)) {

                            try {

                                Main.sf(methodHookParam.thisObject, "closeAction", null);

                            } catch (Exception e3) {

                            }

                        }

                    }

                }));

            } catch (Exception e3) {

            }

        }

        private void hkCheckDel() {

            try {

                this.hooks.add(XposedBridge.hookMethod(MessagesController.class.getDeclaredMethod("checkDeletingTask", Boolean.TYPE), new XC_MethodHook() {

                    public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {

                        if (Main.cfg.b("keep_once", false)) {

                            methodHookParam.setResult(false);

                        }

                    }

                }));

            } catch (Exception e) {

            }

        }

        private void hkNotif() {

            try {

                this.hooks.add(XposedBridge.hookMethod(NotificationsController.class.getDeclaredMethod("removeDeletedMessagesFromNotifications", LongSparseArray.class, Boolean.TYPE), new XC_MethodHook() {

                    public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {

                        if (!Main.cfg.b("save_deleted", true) || ((Boolean) methodHookParam.args[1]).booleanValue()) {

                            return;

                        }

                        methodHookParam.setResult((Object) null);

                    }

                }));

            } catch (Exception e) {

            }

        }

        private void hkNewMsg() {

            try {

                this.hooks.add(XposedBridge.hookMethod(ChatActivity.class.getDeclaredMethod("processNewMessages", ArrayList.class, Boolean.TYPE), new XC_MethodHook() {

                    public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {

                        try {

                            boolean z = false;

                            ArrayList arrayList = (ArrayList) methodHookParam.args[0];

                            if (arrayList == null) {

                                return;

                            }

                            synchronized (HookManager.this.rxRules) {

                                if (Main.cfg.b("filters_enabled", true) && !HookManager.this.rxRules.isEmpty()) {

                                    Iterator it = HookManager.this.rxRules.iterator();

                                    while (true) {

                                        if (it.hasNext()) {

                                            if (((FilterRule) it.next()).channelOnly) {

                                                z = HookManager.this.isCurrentChannel();

                                                break;

                                            }

                                        } else {

                                            break;

                                        }

                                    }

                                    for (int size = arrayList.size() - 1; size >= 0; size--) {

                                        MessageObject messageObject = (MessageObject) arrayList.get(size);

                                        if (messageObject != null && !messageObject.isOut() && messageObject.messageOwner != null) {

                                            String str = messageObject.messageOwner.message;

                                            if (str == null) {

                                                str = "";

                                            }

                                            Iterator it2 = HookManager.this.rxRules.iterator();

                                            while (true) {

                                                if (it2.hasNext()) {

                                                    FilterRule filterRule = (FilterRule) it2.next();

                                                    try {

                                                        if (!filterRule.channelOnly || z) {

                                                            boolean find = filterRule.pattern.matcher(str).find();

                                                            if (filterRule.inverted) {

                                                                find = !find;

                                                            }

                                                            if (find) {

                                                                arrayList.remove(size);

                                                                break;

                                                            }

                                                        }

                                                    } catch (Exception e) {

                                                    }

                                                }

                                            }

                                        }

                                    }

                                }

                            }

                        } catch (Exception e2) {

                        }

                    }

                }));

            } catch (Exception e) {

            }

        }

        private void hkStorySave() {

            try {

                this.hooks.add(XposedBridge.hookMethod(Class.forName("org.telegram.ui.Stories.PeerStoriesView$StoryItemHolder").getDeclaredMethod("allowScreenshots", new Class[0]), new XC_MethodHook() {

                    public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {

                        if (Main.cfg.b("bypass_story_save", false)) {

                            methodHookParam.setResult(true);

                        }

                    }

                }));

            } catch (Exception e) {

            }

            try {

                this.hooks.add(XposedBridge.hookMethod(Class.forName("org.telegram.ui.Stories.StoryViewer").getDeclaredMethod("allowScreenshots", Boolean.TYPE), new XC_MethodHook() {

                    public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {

                        if (Main.cfg.b("bypass_story_save", false)) {

                            methodHookParam.args[0] = true;

                        }

                    }

                }));

            } catch (Exception e2) {

            }

        }

        // re:extera FormatUserStatus: при включённом "Сохранять последний онлайн"

        // скрытые статусы (tr("был(а) недавно","was recently") / tr("на прошлой неделе","last week") / tr("давно","long ago"))

        // заменяются на tr("~ был(а) в HH:MM","~ last seen at HH:MM") — время, когда плагин последний раз

        // видел пользователя в сети. Статус подменяется на точный Offline на

        // время форматирования и восстанавливается сразу после.

        private static final ThreadLocal<Object> lastOnlineSwap = new ThreadLocal<>();

        private void hkFormatUserStatus() {
            try {
                for (Method method : LocaleController.class.getDeclaredMethods()) {
                    if (!"formatUserStatus".equals(method.getName())) {
                        continue;
                    }
                    method.setAccessible(true);
                    this.hooks.add(XposedBridge.hookMethod(method, new XC_MethodHook() {
                        @Override
                        public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
                            try {
                                if (!Main.cfg.b("save_last_online", false)) {
                                    return;
                                }
                                if (methodHookParam.args == null || methodHookParam.args.length < 2 || !isInst(methodHookParam.args[1], CLS_USER)) {
                                    return;
                                }
                                Object user = methodHookParam.args[1];
                                Object st = user != null ? gf(user, "status") : null;
                                if (user == null || st == null) {
                                    return;
                                }
                                boolean isHidden = isInst(st, CLS_STATUS_RECENTLY)
                                        || isInst(st, CLS_STATUS_LAST_WEEK)
                                        || isInst(st, CLS_STATUS_LAST_MONTH)
                                        || isInst(st, CLS_STATUS_EMPTY);
                                if (!isHidden) {
                                    return;
                                }
                                Long ts = presenceLastSeen.get(Long.valueOf(gl(user, "id", 0L)));
                                if (ts == null || ts.longValue() <= 0) {
                                    return;
                                }
                                lastOnlineSwap.set(st);
                                int timeSec = (int) (ts.longValue() > 10000000000L ? (ts.longValue() / 1000L) : ts.longValue());
                                Object exact = newInst(CLS_STATUS_OFFLINE);
                                if (exact != null) {
                                    sf(exact, "expires", Integer.valueOf(timeSec));
                                    try { Main.sf(exact, "was_online", Integer.valueOf(timeSec)); } catch (Throwable ignored) {}
                                    sf(user, "status", exact);
                                }
                            } catch (Throwable t) {}
                        }

                        @Override
                        public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
                            try {
                                Object orig = lastOnlineSwap.get();
                                if (orig != null) {
                                    lastOnlineSwap.remove();
                                    if (methodHookParam.args != null && methodHookParam.args.length >= 2 && isInst(methodHookParam.args[1], CLS_USER)) {
                                        Object user = methodHookParam.args[1];
                                        if (user != null) {
                                            sf(user, "status", orig);
                                        }
                                    }
                                    Object res = methodHookParam.getResult();
                                    if (res instanceof CharSequence) {
                                        String str = res.toString();
                                        if (!str.startsWith("~ ")) {
                                            methodHookParam.setResult("~ " + str);
                                        }
                                    }
                                }
                                if (Main.cfg.isGhost() && methodHookParam.args != null && methodHookParam.args.length >= 2 && isInst(methodHookParam.args[1], CLS_USER)) {
                                    Object user = methodHookParam.args[1];
                                    int acc = (methodHookParam.args[0] instanceof Integer) ? ((Integer) methodHookParam.args[0]).intValue() : UserConfig.selectedAccount;
                                    if (gl(user, "id", 0L) == UserConfig.getInstance(acc).getClientUserId()) {
                                        Object res = methodHookParam.getResult();
                                        if (res != null) {
                                            String onlineStr = "Online";
                                            try {
                                                onlineStr = getStrCompat("Online", "Online");
                                            } catch (Throwable ignored) {}
                                            if (res.toString().equals(onlineStr)) {
                                                methodHookParam.setResult(Main.tr("оффлайн", "offline"));
                                            }
                                        }
                                    }
                                }
                            } catch (Throwable t) {}
                        }
                    }));
                }
            } catch (Throwable t) {
                Main.err("hkFormatUserStatus", new Exception(t));
            }
        }

        private static volatile boolean ownStatusBlock = false;
        private static final Set<Object> ownStatusViews = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap<Object, Boolean>()));
        private static long ownStatusLastReq = 0L;
        private static volatile String ownStatusLastText = null;

        private static void applyOwnStatusText(org.telegram.ui.ActionBar.SimpleTextView[] views, String text) {
            if (views == null) return;
            ownStatusBlock = false;
            try {
                for (org.telegram.ui.ActionBar.SimpleTextView v : views) {
                    if (v != null) {
                        try {
                            v.setText(text, false);
                        } catch (Throwable ignored) {}
                    }
                }
                ownStatusLastText = text;
            } finally {
                ownStatusBlock = true;
            }
        }

        private synchronized void ensureSimpleTextHook() {
            if (simpleTextHooked) return;
            simpleTextHooked = true;
            try {
                for (Method m : org.telegram.ui.ActionBar.SimpleTextView.class.getDeclaredMethods()) {
                    if ("setText".equals(m.getName())) {
                        m.setAccessible(true);
                        this.hooks.add(XposedBridge.hookMethod(m, new XC_MethodHook() {
                            @Override
                            public void beforeHookedMethod(MethodHookParam param) {
                                if (!ownStatusBlock) {
                                    return;
                                }
                                if (ownStatusViews.contains(param.thisObject)) {
                                    param.setResult(Boolean.FALSE);
                                }
                            }
                        }));
                    }
                }
            } catch (Throwable t) {
                Main.err("hkOwnProfText", new Exception(t));
            }
        }

        private void hkOwnProfileStatus() {
            try {
                Field fUidTmp = null;
                Field fViewsTmp = null;
                try {
                    fUidTmp = ProfileActivity.class.getDeclaredField("userId");
                    fUidTmp.setAccessible(true);
                } catch (Throwable ignored) {}
                try {
                    fViewsTmp = ProfileActivity.class.getDeclaredField("onlineTextView");
                    fViewsTmp.setAccessible(true);
                } catch (Throwable ignored) {}
                final Field fUserId = fUidTmp;
                final Field fOnlineViews = fViewsTmp;

                for (Method m : ProfileActivity.class.getDeclaredMethods()) {
                    if ("updateProfileData".equals(m.getName())) {
                        m.setAccessible(true);
                        this.hooks.add(XposedBridge.hookMethod(m, new XC_MethodHook() {
                            @Override
                            public void afterHookedMethod(MethodHookParam param) {
                                try {
                                    if (!Main.cfg.isGhost()) {
                                        ownStatusBlock = false;
                                        ownStatusViews.clear();
                                        return;
                                    }
                                    ProfileActivity act = (ProfileActivity) param.thisObject;
                                    if (fUserId == null || fOnlineViews == null) return;
                                    final int acc = act.getCurrentAccount();
                                    long uid = fUserId.getLong(act);
                                    if (uid != UserConfig.getInstance(acc).getClientUserId()) {
                                        return;
                                    }
                                    Object rawViews = fOnlineViews.get(act);
                                    if (!(rawViews instanceof org.telegram.ui.ActionBar.SimpleTextView[])) {
                                        return;
                                    }
                                    final org.telegram.ui.ActionBar.SimpleTextView[] views = (org.telegram.ui.ActionBar.SimpleTextView[]) rawViews;
                                    if (views.length == 0) {
                                        return;
                                    }
                                    ensureSimpleTextHook();
                                    ownStatusViews.clear();
                                    for (org.telegram.ui.ActionBar.SimpleTextView v : views) {
                                        if (v != null) ownStatusViews.add(v);
                                    }
                                    ownStatusBlock = true;

                                    long nowMs = System.currentTimeMillis();
                                    if (nowMs - ownStatusLastReq > 5000L) {
                                        ownStatusLastReq = nowMs;
                                        Object me = getCurrentUserCompat(UserConfig.getInstance(acc));
                                        MessagesController mc = MessagesController.getInstance(acc);
                                        Object iu = (me != null && mc != null) ? getInputUserCompat(mc, me) : null;
                                        if (iu != null) {
                                            Object req = newInst(CLS_REQ_USERS_GET_USERS);
                                            ArrayList<Object> ids = gList(req, "id");
                                            if (ids == null) { ids = new ArrayList<>(); sf(req, "id", ids); }
                                            ids.add(iu);
                                            sendReqCompat(ConnectionsManager.getInstance(acc), req, new RespCb() {
                                                @Override
                                                public void run(final Object response, final Object error) {
                                                    Main.ui(new Runnable() {
                                                        @Override
                                                        public void run() {
                                                            String txt = Main.tr("оффлайн", "offline");
                                                            try {
                                                                Object objs = response != null ? Main.gf(response, "objects") : null;
                                                                if (objs instanceof ArrayList && !((ArrayList) objs).isEmpty()) {
                                                                    Object first = ((ArrayList) objs).get(0);
                                                                    if (isInst(first, CLS_USER)) {
                                                                        Object st = gf(first, "status");
                                                                        if (isInst(st, CLS_STATUS_ONLINE)) {
                                                                            String fmt = formatUserStatusCompat(acc, first);
                                                                            if (fmt != null) txt = fmt;
                                                                        } else if (st != null && gi(st, "expires", 0) > 0) {
                                                                            String fmt = LocaleController.formatDateTime(gi(st, "expires", 0), true);
                                                                            if (fmt != null) txt = fmt;
                                                                        }
                                                                    }
                                                                }
                                                            } catch (Throwable ignored) {}
                                                            applyOwnStatusText(views, txt);
                                                        }
                                                    });
                                                }
                                            });
                                            return;
                                        }
                                    }
                                    String cached = ownStatusLastText;
                                    applyOwnStatusText(views, cached != null ? cached : Main.tr("оффлайн", "offline"));
                                } catch (Throwable ignored) {}
                            }
                        }));
                    }
                }
            } catch (Throwable t) {
                Main.err("hkOwnProf", new Exception(t));
            }
        }

        private void hkHideAdsOnly() {
            try {
                Class<?> vaCls = Class.forName("org.telegram.messenger.video.VideoAds");
                for (Method m : vaCls.getDeclaredMethods()) {
                    String mn = m.getName();
                    int pc = m.getParameterTypes().length;
                    if (pc != 0) continue;
                    if ("load".equals(mn)) {
                        m.setAccessible(true);
                        this.hooks.add(XposedBridge.hookMethod(m, new XC_MethodHook() {
                            @Override
                            public void beforeHookedMethod(MethodHookParam param) {
                                if (!Main.cfg.b("hide_ads", true)) return;
                                try {
                                    Object va = param.thisObject;
                                    Main.sf(va, "loading", Boolean.FALSE);
                                    Main.sf(va, "loaded", Boolean.TRUE);
                                    Object ads = Main.gf(va, "ads");
                                    if (ads instanceof Collection) {
                                        ((Collection) ads).clear();
                                    }
                                } catch (Throwable ignored) {}
                                param.setResult(null);
                            }
                        }));
                    } else if ("schedule".equals(mn) || "show".equals(mn)) {
                        m.setAccessible(true);
                        this.hooks.add(XposedBridge.hookMethod(m, new XC_MethodHook() {
                            @Override
                            public void beforeHookedMethod(MethodHookParam param) {
                                if (Main.cfg.b("hide_ads", true)) {
                                    param.setResult(null);
                                }
                            }
                        }));
                    } else if ("isPopupShown".equals(mn)) {
                        m.setAccessible(true);
                        this.hooks.add(XposedBridge.hookMethod(m, new XC_MethodHook() {
                            @Override
                            public void beforeHookedMethod(MethodHookParam param) {
                                if (Main.cfg.b("hide_ads", true)) {
                                    param.setResult(Boolean.FALSE);
                                }
                            }
                        }));
                    }
                }
            } catch (Throwable ignored) {}
        }

        private void hkHideFeedAdsOnly() {
            try {
                Class<?> ctrlCls = Class.forName("com.exteragram.messenger.feed.ads.FeedAdController");
                for (Method m : ctrlCls.getDeclaredMethods()) {
                    String mn = m.getName();
                    if ("isEnabled".equals(mn)) {
                        m.setAccessible(true);
                        this.hooks.add(XposedBridge.hookMethod(m, new XC_MethodHook() {
                            @Override
                            public void beforeHookedMethod(MethodHookParam param) {
                                if (Main.cfg.b("hide_feed_ads", true)) {
                                    param.setResult(Boolean.FALSE);
                                }
                            }
                        }));
                    } else if ("nextAd".equals(mn)) {
                        m.setAccessible(true);
                        this.hooks.add(XposedBridge.hookMethod(m, new XC_MethodHook() {
                            @Override
                            public void beforeHookedMethod(MethodHookParam param) {
                                if (Main.cfg.b("hide_feed_ads", true)) {
                                    param.setResult(null);
                                }
                            }
                        }));
                    }
                }
            } catch (Throwable ignored) {}

            try {
                Class<?> injCls = Class.forName("com.exteragram.messenger.feed.ads.FeedAdInjector");
                for (Method m : injCls.getDeclaredMethods()) {
                    if ("refresh".equals(m.getName())) {
                        m.setAccessible(true);
                        this.hooks.add(XposedBridge.hookMethod(m, new XC_MethodHook() {
                            @Override
                            public void afterHookedMethod(MethodHookParam param) {
                                if (!Main.cfg.b("hide_feed_ads", true)) return;
                                try {
                                    Object obj = param.thisObject;
                                    if (obj != null) {
                                        obj.getClass().getMethod("clear").invoke(obj);
                                    }
                                } catch (Throwable ignored) {}
                            }
                        }));
                        break;
                    }
                }
            } catch (Throwable ignored) {}

            try {
                Class<?> parserCls = Class.forName("com.exteragram.messenger.feed.ads.FeedAdParser");
                for (Method m : parserCls.getDeclaredMethods()) {
                    if ("parse".equals(m.getName())) {
                        m.setAccessible(true);
                        this.hooks.add(XposedBridge.hookMethod(m, new XC_MethodHook() {
                            @Override
                            public void beforeHookedMethod(MethodHookParam param) {
                                if (Main.cfg.b("hide_feed_ads", true)) {
                                    param.setResult(new ArrayList<>());
                                }
                            }
                        }));
                        break;
                    }
                }
            } catch (Throwable ignored) {}
        }

        private void hkLocalRead() {
            try {
                XC_MethodHook markDialogHook = new XC_MethodHook() {
                    @Override
                    public void beforeHookedMethod(MethodHookParam param) {
                        try {
                            if (!Main.cfg.isGhost()) {
                                return;
                            }
                            if (!Main.cfg.b("local_read_msgs", true)) {
                                param.setResult(null);
                                return;
                            }
                            long did = (param.args != null && param.args.length > 0 && param.args[0] instanceof Number)
                                    ? ((Number) param.args[0]).longValue() : 0L;
                            if (did != 0L) {
                                String key = "local_read_groups";
                                String fallbackKey = "local_read_group";
                                if (did > 0L) {
                                    key = "local_read_private";
                                    fallbackKey = null;
                                } else {
                                    MessagesController mc = (param.thisObject instanceof MessagesController)
                                            ? (MessagesController) param.thisObject
                                            : MessagesController.getInstance(UserConfig.selectedAccount);
                                    Object chat = mc != null ? getChatCompat(mc, -did) : null;
                                    if (chat != null && chatIsChannel(chat) && !gb(chat, "megagroup", false)) {
                                        key = "local_read_channels";
                                        fallbackKey = "local_read_channel";
                                    }
                                }
                                boolean allowLocalRead = Main.cfg.prefs().contains(key)
                                        ? Main.cfg.b(key, true)
                                        : (fallbackKey != null ? Main.cfg.b(fallbackKey, true) : true);
                                if (!allowLocalRead) {
                                    param.setResult(null);
                                }
                            }
                        } catch (Throwable ignored) {}
                    }
                };
                for (Method m : MessagesController.class.getDeclaredMethods()) {
                    String mn = m.getName();
                    if ("markDialogAsRead".equals(mn)) {
                        m.setAccessible(true);
                        this.hooks.add(XposedBridge.hookMethod(m, markDialogHook));
                    } else if ("markMessageContentAsRead".equals(mn)) {
                        m.setAccessible(true);
                        this.hooks.add(XposedBridge.hookMethod(m, new XC_MethodHook() {
                            @Override
                            public void beforeHookedMethod(MethodHookParam param) {
                                if (Main.cfg.factive("ghost_no_read", 1)) {
                                    param.setResult(null);
                                }
                            }
                        }));
                    }
                }
            } catch (Throwable ignored) {}

            try {
                Class<?> scCls = Main.resolveClass("org.telegram.ui.Stories.StoriesController", "org.telegram.messenger.StoriesController");
                if (scCls != null) {
                    XC_MethodHook storyReadHook = new XC_MethodHook() {
                        @Override
                        public void beforeHookedMethod(MethodHookParam param) {
                            if (Main.cfg.isGhost() && !Main.cfg.b("local_read_stories", true)) {
                                param.setResult(Boolean.FALSE);
                            }
                        }
                    };
                    for (Method m : scCls.getDeclaredMethods()) {
                        if ("markStoryAsRead".equals(m.getName())) {
                            m.setAccessible(true);
                            this.hooks.add(XposedBridge.hookMethod(m, storyReadHook));
                        }
                    }
                }
            } catch (Throwable ignored) {}
        }

        private void hkUpdDlg() {
            // Disabled in accordance with re:extera v2 (not needed, avoids interference)
        }

        private void hkFwdMsg() {

            Method[] declaredMethods;

            try {

                for (Method method : SendMessagesHelper.class.getDeclaredMethods()) {

                    if ("sendMessage".equals(method.getName())) {

                        Class<?>[] parameterTypes = method.getParameterTypes();

                        if (parameterTypes.length >= 7 && parameterTypes[0] == ArrayList.class && parameterTypes[1] == Long.TYPE) {

                            this.hooks.add(XposedBridge.hookMethod(method, new XC_MethodHook() {

                                public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {

                                    if (Main.cfg.b("bypass_noforward", false)) {

                                        try {

                                            ArrayList arrayList = (ArrayList) methodHookParam.args[0];

                                            if (arrayList != null) {

                                                Iterator it = arrayList.iterator();

                                                while (it.hasNext()) {

                                                    MessageObject messageObject = (MessageObject) it.next();

                                                    if (messageObject != null && messageObject.messageOwner != null) {

                                                        messageObject.messageOwner.noforwards = false;

                                                    }

                                                }

                                            }

                                        } catch (Exception e) {

                                        }

                                    }

                                }

                            }));

                            return;

                        }

                    }

                }

            } catch (Exception e) {

            }

        }

        private void hkReForward() {

            Method[] declaredMethods;

            try {

                for (Method method : SendMessagesHelper.class.getDeclaredMethods()) {

                    if ("sendMessage".equals(method.getName())) {

                        Class<?>[] parameterTypes = method.getParameterTypes();

                        if (parameterTypes.length >= 7 && parameterTypes[0] == ArrayList.class && parameterTypes[1] == Long.TYPE) {

                            this.hooks.add(XposedBridge.hookMethod(method, new XC_MethodHook() {

                                public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {

                                    if (Main.cfg.b("bypass_noforward", false) && Main.cfg.i("fwd_mode", 0) != 1) {

                                        try {

                                            ArrayList arrayList = (ArrayList) methodHookParam.args[0];

                                            if (arrayList != null && !arrayList.isEmpty()) {

                                                ArrayList arrayList2 = new ArrayList();

                                                ArrayList arrayList3 = new ArrayList();

                                                Iterator it = arrayList.iterator();

                                                while (it.hasNext()) {

                                                    MessageObject messageObject = (MessageObject) it.next();

                                                    if (messageObject == null || messageObject.messageOwner == null || !(messageObject.messageOwner.noforwards || messageObject.isSecret() || messageObject.isSecretMedia())) {

                                                        arrayList3.add(messageObject);

                                                    } else {

                                                        arrayList2.add(messageObject);

                                                    }

                                                }

                                                if (arrayList2.isEmpty()) {

                                                    return;

                                                }

                                                if (arrayList3.isEmpty()) {

                                                    methodHookParam.setResult(0);

                                                } else {

                                                    methodHookParam.args[0] = arrayList3;

                                                }

                                            }

                                        } catch (Exception e) {

                                        }

                                    }

                                }

                            }));

                            return;

                        }

                    }

                }

            } catch (Exception e) {

            }

        }

        private volatile ChatActivity currentCa = null;

        private static synchronized void unbindAllDeletedEmojiDrawables() {
            try {
                ArrayList<ChatMessageCell> cells = new ArrayList<>();
                cells.addAll(deletedEmojiDrawables.keySet());
                for (ChatMessageCell c : deletedEmojiListeners.keySet()) {
                    if (!cells.contains(c)) cells.add(c);
                }
                for (ChatMessageCell cell : cells) {
                    if (cell != null) {
                        unbindDeletedEmojiDrawable(cell);
                    }
                }
                deletedEmojiDrawables.clear();
                deletedEmojiListeners.clear();
            } catch (Throwable ignored) {}
        }

        public void onUnload() {

            ownStatusBlock = false;

            ownStatusViews.clear();

            ownStatusLastText = null;

            currentCa = null;

            unbindAllDeletedEmojiDrawables();

            deletedCellIds.clear();

            pendingDel.clear();

            Main.injectedMenus.clear();

            Main.injectedMenuIds.clear();

            updatesHooked = false;
            premHooked = false;
            flagHooked = false;
            onceHooked = false;
            storySaveHooked = false;
            noFwdHooked = false;
            filterShadowbanHooked = false;
            formatStatusHooked = false;
            ownProfileHooked = false;
            simpleTextHooked = false;
            localReadHooked = false;
            drawOutboundsHooked = false;
            hideAdsHooked = false;
            hideFeedAdsHooked = false;
            setMsgHooked = false;
            measureTimeHooked = false;
            nflHooked = false;
            nflLimitHooked = false;
            schedHooked = false;
            sendReqHooked = false;
            channelTitleHooked = false;

            if (this.sendReqHook != null) {

                this.sendReqHook.unhook();

            }

            Iterator<XC_MethodHook.Unhook> it = this.hooks.iterator();

            while (it.hasNext()) {

                try {

                    it.next().unhook();

                } catch (Exception e) {

                }

            }

            this.hooks.clear();

        }

    }

    public static boolean pyIsRemoved(long j, int i) {

        return db != null && db.isRem(j, i);

    }

    public static boolean pyHasEdits(long j, int i) {

        return db != null && db.hasEdits(j, i);

    }

    public static void pyWipeAll() {

        if (db != null) {

            db.wipe();

        }

    }

    public static boolean pyGetBool(String str, boolean z) {

        return cfg != null ? cfg.b(str, z) : z;

    }

    public static void pyProcessEditUpdate(int account, Object update) {

        if (hm != null && hm.updatesHooked) {

            return;

        }

        if (cfg != null && cfg.b("save_edits", true) && update != null) {

            checkAndSaveEdit(update, account);

        }

    }

    public static boolean pyHasExclusions() {

        return !ExclusionsStore.map.isEmpty();

    }

    public static boolean pyHasDeleted() {

        return !deletedStore.isEmpty();

    }

    public static void pySetBool(String str, boolean z) {

        if (cfg != null) {

            cfg.set(str, z);

        }

        if ("keep_app_alive".equals(str)) {

            updateKeepAlive();

        }

        if ("fake_premium".equals(str)) {

            if (z) {

                applyLocalPremium();

            } else {

                revertPremium();

            }

        }

        if (hm != null) {

            hm.ensureDynamicHooks();

        }

    }

    public static int pyGetInt(String str, int i) {

        return cfg != null ? cfg.i(str, i) : i;

    }

    public static void pySetInt(String str, int i) {

        if (cfg != null) {

            cfg.set(str, i);

        }

        if (hm != null) {

            hm.ensureDynamicHooks();

        }

    }

    public static void pyToggleGhost() {

        toggleGhost();

    }

    public static boolean pyIsGhost() {

        return isGhost();

    }

    public static ArrayList<Long> pyGetReadWhitelist() {

        return db != null ? db.getReadWhitelist() : new ArrayList<>();

    }

    public static String pyExportDeleted() {
        return db != null ? db.exportAllDeletedJson() : "[]";
    }

    public static int pyImportDeleted(String jsonStr) {
        return db != null ? db.importAllDeletedJson(jsonStr) : 0;
    }

    public static String pyEncryptBackup(String plainText, String password) {
        try {
            byte[] raw = plainText.getBytes("UTF-8");
            java.io.ByteArrayOutputStream baos = new java.io.ByteArrayOutputStream();
            java.util.zip.DeflaterOutputStream dos = new java.util.zip.DeflaterOutputStream(baos);
            dos.write(raw);
            dos.close();
            byte[] compressed = baos.toByteArray();

            byte[] salt = new byte[16];
            byte[] iv = new byte[12];
            java.security.SecureRandom sr = new java.security.SecureRandom();
            sr.nextBytes(salt);
            sr.nextBytes(iv);

            javax.crypto.SecretKeyFactory kf = javax.crypto.SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
            javax.crypto.spec.PBEKeySpec spec = new javax.crypto.spec.PBEKeySpec(password.toCharArray(), salt, 120000, 256);
            byte[] keyBytes = kf.generateSecret(spec).getEncoded();
            javax.crypto.spec.SecretKeySpec key = new javax.crypto.spec.SecretKeySpec(keyBytes, "AES");

            javax.crypto.Cipher cipher = javax.crypto.Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(javax.crypto.Cipher.ENCRYPT_MODE, key, new javax.crypto.spec.GCMParameterSpec(128, iv));
            byte[] ct = cipher.doFinal(compressed);

            byte[] out = new byte[salt.length + iv.length + ct.length];
            System.arraycopy(salt, 0, out, 0, salt.length);
            System.arraycopy(iv, 0, out, salt.length, iv.length);
            System.arraycopy(ct, 0, out, salt.length + iv.length, ct.length);
            return android.util.Base64.encodeToString(out, android.util.Base64.NO_WRAP);
        } catch (Throwable t) {
            err("encBackup", new Exception(t));
            return null;
        }
    }

    public static String pyDecryptBackup(String b64, String password) {
        try {
            byte[] all = android.util.Base64.decode(b64, android.util.Base64.DEFAULT);
            if (all == null || all.length < 29) return null;
            byte[] salt = new byte[16];
            byte[] iv = new byte[12];
            byte[] ct = new byte[all.length - 28];
            System.arraycopy(all, 0, salt, 0, 16);
            System.arraycopy(all, 16, iv, 0, 12);
            System.arraycopy(all, 28, ct, 0, ct.length);

            javax.crypto.SecretKeyFactory kf = javax.crypto.SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
            javax.crypto.spec.PBEKeySpec spec = new javax.crypto.spec.PBEKeySpec(password.toCharArray(), salt, 120000, 256);
            byte[] keyBytes = kf.generateSecret(spec).getEncoded();
            javax.crypto.spec.SecretKeySpec key = new javax.crypto.spec.SecretKeySpec(keyBytes, "AES");

            javax.crypto.Cipher cipher = javax.crypto.Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(javax.crypto.Cipher.DECRYPT_MODE, key, new javax.crypto.spec.GCMParameterSpec(128, iv));
            byte[] compressed = cipher.doFinal(ct);

            java.io.ByteArrayOutputStream baos = new java.io.ByteArrayOutputStream();
            java.util.zip.InflaterInputStream iis = new java.util.zip.InflaterInputStream(new java.io.ByteArrayInputStream(compressed));
            byte[] buf = new byte[4096];
            int n;
            while ((n = iis.read(buf)) != -1) {
                baos.write(buf, 0, n);
            }
            iis.close();
            return new String(baos.toByteArray(), "UTF-8");
        } catch (Throwable t) {
            return null;
        }
    }

    public static boolean pyAddReadWhitelist(long j) {

        return db != null && db.addReadWhitelist(j);

    }

    public static boolean pyRemoveReadWhitelist(long j) {

        return db != null && db.removeReadWhitelist(j);

    }

    public static ArrayList<String> pyGetRegexPatterns() {

        return db != null ? db.getRegex() : new ArrayList<>();

    }

    public static boolean pyAddRegex(String str) {

        boolean z = db != null && db.addRegex(str);

        if (z && hm != null) {

            hm.rebuildRegex();

        }

        return z;

    }

    public static boolean pyRemoveRegex(String str) {

        boolean z = db != null && db.removeRegex(str);

        if (z && hm != null) {

            hm.rebuildRegex();

        }

        return z;

    }

    public static void pyRebuildRegex() {

        if (hm != null) {

            hm.rebuildRegex();

        }

    }

    public static ArrayList<Long> pyGetPresenceTracked() {

        return new ArrayList<>(presenceTracked);

    }

    public static void pyAddPresenceTracked(long j) {

        if (j > 0) {

            presenceTracked.add(Long.valueOf(j));

            presenceDirty = true;

        }

    }

    public static void pyRemovePresenceTracked(long j) {

        presenceTracked.remove(Long.valueOf(j));

        presenceDirty = true;

    }

    public static ArrayList<String> pyGetPresenceRecords() {

        ArrayList<String> arrayList = new ArrayList<>();

        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd.MM.yy HH:mm:ss", Locale.getDefault());

        for (Map.Entry<Long, ArrayList<long[]>> entry : presenceRecords.entrySet()) {

            long longValue = entry.getKey().longValue();

            ArrayList<long[]> value = entry.getValue();

            if (value != null) {

                for (int size = value.size() - 1; size >= 0 && arrayList.size() < 200; size--) {

                    long[] jArr = value.get(size);

                    arrayList.add("id" + longValue + " · " + simpleDateFormat.format(new Date(jArr[0] * 1000)) + " - " + simpleDateFormat.format(new Date(jArr[1] * 1000)));

                }

            }

        }

        return arrayList;

    }

    public static void pyWipePresence() {

        presenceRecords.clear();

        presenceLamp.clear();

        presenceOpen.clear();

        presenceDirty = true;

        savePresence();

    }


    // ==================== Python helpers: Exclusions & Shadowban ====================
    public static int pyExclusionGetMode(long did, boolean isReading) {
        return ExclusionsStore.getMode(did, isReading);
    }

    public static void pyExclusionSet(long did, int reading, int typing) {
        ExclusionsStore.set(did, reading, typing);
    }

    public static void pyExclusionRemove(long did) {
        ExclusionsStore.remove(did);
    }

    public static List<DialogExclusion> pyExclusionAll() {
        return ExclusionsStore.all();
    }

    public static List<ShadowbanEntry> pyShadowbanAll() {
        return ShadowbanStore.all();
    }

    public static void pyShadowbanAdd(long uid, boolean hideDialog, boolean hideInGroups) {
        ShadowbanStore.add(uid, hideDialog, hideInGroups);
    }

    public static void pyShadowbanRemove(long uid) {
        ShadowbanStore.remove(uid);
    }

    public static ShadowbanEntry pyShadowbanGet(long uid) {
        return ShadowbanStore.map.get(Long.valueOf(uid));
    }
}
