// sub_5c5d40 at 0x5c5d40, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_5c5d40(int64_t x0)
{
    stack_10[0] = x22; stack_10[1] = x21;
    stack_20[0] = x20; stack_20[1] = x19;
    w9 = 0x74;
    x21 += 0xf94;
    w8 = w0;
    __asm("smaddl x20, w0, w9, x21");
    __asm("sxtw x19, w8");
    x22 = x20;
    w0 = *(void*)(x22 + 8);
    if (w0 >= 1) {
        w8 = *(void*)(x20);
        if (w0 != w8) {
            w8 = *(void*)(x20 + 4);
            if (w0 != w8) {
                sub_5cb270();
                *(void*)(x22) = wzr;
            }
        }
    }
    w8 = 0x74;
    __asm("smaddl x22, w19, w8, x21");
    w0 = *(void*)(x22 + 12);
    if (w0 >= 1) {
        w8 = *(void*)(x20);
        if (w0 != w8) {
            w8 = *(void*)(x20 + 4);
            if (w0 != w8) {
                sub_5cb270();
                *(void*)(x22) = wzr;
            }
        }
    }
    w8 = 0x74;
    __asm("smaddl x22, w19, w8, x21");
    w0 = *(void*)(x22 + 16);
    if (w0 >= 1) {
        w8 = *(void*)(x20);
        if (w0 != w8) {
            w8 = *(void*)(x20 + 4);
            if (w0 != w8) {
                sub_5cb270();
                *(void*)(x22) = wzr;
            }
        }
    }
    w8 = 0x74;
    __asm("smaddl x22, w19, w8, x21");
    w0 = *(void*)(x22 + 0x14);
    if (w0 >= 1) {
        w8 = *(void*)(x20);
        if (w0 != w8) {
            w8 = *(void*)(x20 + 4);
            if (w0 != w8) {
                sub_5cb270();
                *(void*)(x22) = wzr;
            }
        }
    }
    w8 = 0x74;
    __asm("smaddl x22, w19, w8, x21");
    w0 = *(void*)(x22 + 0x18);
    if (w0 >= 1) {
        w8 = *(void*)(x20);
        if (w0 != w8) {
            w8 = *(void*)(x20 + 4);
            if (w0 != w8) {
                sub_5cb270();
                *(void*)(x22) = wzr;
            }
        }
    }
    w8 = 0x74;
    __asm("smaddl x22, w19, w8, x21");
    w0 = *(void*)(x22 + 0x1c);
    if (w0 >= 1) {
        w8 = *(void*)(x20);
        if (w0 != w8) {
            w8 = *(void*)(x20 + 4);
            if (w0 != w8) {
                sub_5cb270();
                *(void*)(x22) = wzr;
            }
        }
    }
    w8 = 0x74;
    __asm("smaddl x22, w19, w8, x21");
    w0 = *(void*)(x22 + 0x20);
    if (w0 >= 1) {
        w8 = *(void*)(x20);
        if (w0 != w8) {
            w8 = *(void*)(x20 + 4);
            if (w0 != w8) {
                sub_5cb270();
                *(void*)(x22) = wzr;
            }
        }
    }
    w8 = 0x74;
    __asm("smaddl x21, w19, w8, x21");
    w0 = *(void*)(x21 + 0x24);
    if (w0 < 1) {
label_5c5f04:
        w8 = *(void*)(x20);
    } else {
        w8 = *(void*)(x20);
        if (w0 != w8) {
            w8 = *(void*)(x20 + 4);
            if (w0 != w8) {
                sub_5cb270();
                *(void*)(x21) = wzr;
            }
            goto label_5c5f04;
        }
    }
    if (w8 >= 1) {
        sub_5cb260(w8, 0x2401, 1);
        sub_5cb270(*(void*)(x20));
    }
    w0 = *(void*)(x20 + 4);
    if (w0 >= 1) {
        sub_5cb260(x0, 0x2401, 1);
        sub_5cb270(*(void*)(x20 + 4));
    }
    __asm("movi v0.2d, #0x0");
    x8 += 0x390;
    __asm("lsl x9, x19, #0x6");
    x8 += x9;
    x10 += 0x990;
    x11 += 0xd90;
    x9 = x10 + x9;
    *(void*)(x8)[0] = 0; *(void*)(x8)[1] = 0;
    __asm("lsl x10, x19, #0x4");
    *(void*)(x8 + 0x20)[0] = 0; *(void*)(x8 + 0x20)[1] = 0;
    x8 += 0x790;
    *(void*)(x9)[0] = 0; *(void*)(x9)[1] = 0;
    *(void*)(x9 + 0x20)[0] = 0; *(void*)(x9 + 0x20)[1] = 0;
    x8 += x10;
    x9 += 0x890;
    x9 += x10;
    *(void*)(x20 + 0x70) = wzr;
    *(void*)(x8)[0] = xzr; *(void*)(x8)[1] = xzr;
    x8 = x11 + x10;
    x11 += 0xe90;
    *(void*)(x9)[0] = xzr; *(void*)(x9)[1] = xzr;
    x9 = x11 + x10;
    *(void*)(x20 + 16)[0] = 0; *(void*)(x20 + 16)[1] = 0;
    *(void*)(x20 + 0x30)[0] = 0; *(void*)(x20 + 0x30)[1] = 0;
    *(void*)(x20 + 0x50)[0] = 0; *(void*)(x20 + 0x50)[1] = 0;
    *(void*)(x20) = 0;
    *(void*)(x8)[0] = xzr; *(void*)(x8)[1] = xzr;
    *(void*)(x9)[0] = xzr; *(void*)(x9)[1] = xzr;
    x20 = stack_20[0]; x19 = stack_20[1];
    x22 = stack_10[0]; x21 = stack_10[1];
    return x0;
}

