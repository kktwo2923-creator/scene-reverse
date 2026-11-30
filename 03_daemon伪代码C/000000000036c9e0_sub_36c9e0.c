// sub_36c9e0 at 0x36c9e0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_36c9e0()
{
    x10 = x30;
    x11 = x27;
    x12 = x28;
    x6 = *(uint64_t*)0x6b8b98;
    if (x6 == 0) {
        x27 = x11;
        x28 = x12;
        return sub_36c950(); /* tail call */
    } else {
        x7 = *(uint64_t*)0x6a59f0;
        if (x7 == 0) {
            x27 = x11;
            x28 = x12;
            return sub_36c950(); /* tail call */
        } else {
            x8 = x0;
            sub_36ce20();
            x0 = x8;
            if (x28 == 0) {
                if (w0 != 0x1b) {
                    x27 = x11;
                    x28 = x12;
                    return sub_36c950(); /* tail call */
                } else {
                    w7 = 1;
                    x8 += 0x640;
                    while (true) {
                        __asm("ldaxr w9, [x8]");
                        if (w9 != 0) {
                            break;
                        } else {
                            __asm("stlxr w9, w7, [x8]");
                            if (x9 != 0) {
                                continue;
                            } else {
                                goto label_36caa0;
                            }
                        }
                    }
                    x27 = x11;
                    x28 = x12;
                    return sub_36c950(); /* tail call */
                }
            } else {
                x6 = *(void*)(x28 + 0x30);
                if (x6 == 0) {
                    x27 = x11;
                    x28 = x12;
                    return sub_36c950(); /* tail call */
                } else {
                    x7 = *(void*)(x6 + 0x148);
                    if (w7 == 0) {
                        x27 = x11;
                        x28 = x12;
                        return sub_36c950(); /* tail call */
                    } else {
                        x8 = *(void*)(x6 + 0xb8);
                        if (x8 == 0) {
                            x27 = x11;
                            x28 = x12;
                            return sub_36c950(); /* tail call */
                        } else {
                            x7 = *(void*)(x8 + 0x68);
                            if (x7 == 0) {
                                x27 = x11;
                                x28 = x12;
                                return sub_36c950(); /* tail call */
                            } else {
                                x4 = *(void*)(x6 + 0x150);
                                if (x4 == 0) {
                                    x27 = x11;
                                    x28 = x12;
                                    return sub_36c950(); /* tail call */
                                } else {
                                    x8 = *(void*)(x6 + 0x14c);
                                    if (w8 != 0) {
                                        x27 = x11;
                                        x28 = x12;
                                        return sub_36c950(); /* tail call */
                                    } else {
                                        x3 = *(uint64_t*)0x6b8b98;
                                        x5 = &sub_36c950;
                                        x13 = *(uint64_t*)0x6a59f0;
                                        x27 = x11;
                                        x28 = x12;
                                        goto *x13; /* computed jump */
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
label_36caa0:
    x3 = *(uint64_t*)0x6b8b98;
    x4 += 0x140;
    x5 = &sub_36c430;
    x13 = *(uint64_t*)0x6a59f0;
    x27 = x11;
    x28 = x12;
    goto *x13; /* computed jump */
}

