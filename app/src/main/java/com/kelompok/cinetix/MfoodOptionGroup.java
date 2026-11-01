package com.kelompok.cinetix;

import java.util.Arrays;
import java.util.List;

/**
 * Satu kelompok pilihan, misalnya "Pilihan Minuman".
 * - Wajib (radio)   : harus pilih tepat 1.
 * - Tambahan (checkbox): boleh pilih beberapa atau tidak sama sekali.
 */
public class MfoodOptionGroup {

    private final String title;
    private final boolean multiple;
    private final List<MfoodOption> options;

    private MfoodOptionGroup(String title, boolean multiple, List<MfoodOption> options) {
        this.title = title;
        this.multiple = multiple;
        this.options = options;
    }

    /** Kelompok wajib: pilih tepat satu (tampil sebagai radio). */
    public static MfoodOptionGroup single(String title, MfoodOption... options) {
        return new MfoodOptionGroup(title, false, Arrays.asList(options));
    }

    /** Kelompok tambahan: boleh pilih beberapa (tampil sebagai checkbox). */
    public static MfoodOptionGroup multiple(String title, MfoodOption... options) {
        return new MfoodOptionGroup(title, true, Arrays.asList(options));
    }

    public String getTitle() { return title; }
    public boolean isMultiple() { return multiple; }
    public boolean isRequired() { return !multiple; }
    public List<MfoodOption> getOptions() { return options; }
}
