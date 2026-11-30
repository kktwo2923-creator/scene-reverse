// sub_5c5ae8 at 0x5c5ae8, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int32_t sub_5c5ae8(int64_t x0)
{
    stack_10 = x27;
    stack_20[0] = x26; stack_20[1] = x25;
    stack_30[0] = x24; stack_30[1] = x23;
    stack_40[0] = x22; stack_40[1] = x21;
    stack_50[0] = x20; stack_50[1] = x19;
    w8 = 0x74;
    x22 += 0xf94;
    __asm("smaddl x21, w0, w8, x22");
    w8 = *(void*)(x21);
    if (w8 > 0) {
label_5c5b2c:
        x20 = stack_50[0]; x19 = stack_50[1];
        x22 = stack_40[0]; x21 = stack_40[1];
        x24 = stack_30[0]; x23 = stack_30[1];
        x26 = stack_20[0]; x25 = stack_20[1];
        x27 = stack_10;
        return w0;
    } else {
        w8 = *(void*)(x21 + 4);
        if (w8 <= 0) {
            w19 = w0;
            x8 += 0x390;
            __asm("sxtw x23, w19");
            __asm("movi v0.2d, #0x0");
            __asm("lsl x9, x23, #0x6");
            x10 += 0x990;
            x8 += x9;
            x9 = x10 + x9;
            x10 += 0x790;
            w24 = 0x74;
            x20 = xzr;
            *(void*)(x8)[0] = 0; *(void*)(x8)[1] = 0;
            x26 += 0x910;
            *(void*)(x8 + 0x20)[0] = 0; *(void*)(x8 + 0x20)[1] = 0;
            *(void*)(x9)[0] = 0; *(void*)(x9)[1] = 0;
            __asm("lsl x8, x23, #0x4");
            *(void*)(x9 + 0x20)[0] = 0; *(void*)(x9 + 0x20)[1] = 0;
            x9 += 0x890;
            x10 += x8;
            x9 += x8;
            *(void*)(x21 + 0x70) = wzr;
            *(void*)(x21 + 0x60) = 0;
            *(void*)(x10)[0] = xzr; *(void*)(x10)[1] = xzr;
            x10 += 0xd90;
            *(void*)(x9)[0] = xzr; *(void*)(x9)[1] = xzr;
            x9 += 0xe90;
            x10 += x8;
            x8 = x9 + x8;
            __asm("smaddl x9, w23, w24, x22");
            *(void*)(x21)[0] = 0; *(void*)(x21)[1] = 0;
            *(void*)(x21 + 0x20)[0] = 0; *(void*)(x21 + 0x20)[1] = 0;
            x25 = x9 + 8;
            *(void*)(x21 + 0x40)[0] = 0; *(void*)(x21 + 0x40)[1] = 0;
            *(void*)(x10)[0] = xzr; *(void*)(x10)[1] = xzr;
            *(void*)(x8)[0] = xzr; *(void*)(x8)[1] = xzr;
            while (true) {
label_5c5c2c:
                x27 = *(void*)(x26);
                w0 = w19;
                w1 = w20;
                w2 = *(void*)(x21 + (x27 << 2));
                if (w2 <= 0) {
                    w0 = sub_5c673c(x0, x1, -1, 1);
                    if (w0 >= 1) {
                        *(void*)(x21 + (x27 << 2)) = w0;
label_5c5bf4:
                        __asm("smaddl x8, w23, w24, x22");
                        *(void*)(x25 + (x20 << 2)) = w0;
                        x9 = x8 + (x27 << 2);
                        x8 += (x27 << 5);
                        x10 = *(void*)(x9 + 0x28);
                        x8 += (x10 << 2);
                        *(void*)(x8 + 0x30) = w20;
                        w8 = *(void*)(x9 + 0x28);
                        w8 += 1;
                        *(void*)(x9 + 0x28) = w8;
                    }
                } else {
                    w0 = sub_5c673c(x0, x1, x2, wzr);
                    if (w0 >= 1) {
                        goto label_5c5bf4;
                    } else {
                    }
                }
            }
label_5c5c74:
            w19 = *(void*)(x21);
            if (w19 >= 1) {
                sub_5cb260(w19, 0x2403, 1);
                sub_5cb260(w19, 0x2400, 1);
            }
            w19 = *(void*)(x21 + 4);
            if (w19 < 1) {
                goto label_5c5b2c;
            } else {
                sub_5cb260(w19, 0x2403, 1);
                x20 = stack_50[0]; x19 = stack_50[1];
                x22 = stack_40[0]; x21 = stack_40[1];
                x24 = stack_30[0]; x23 = stack_30[1];
                x26 = stack_20[0]; x25 = stack_20[1];
                x27 = stack_10;
                return sub_5cb260(w19, 0x2400, 1); /* tail call */
            }
        } else {
            goto label_5c5b2c;
        }
    }
    x20 += 1;
    x26 += 0x20;
    if (x20 != 8) {
        goto label_5c5c2c;
    }
    goto label_5c5c74;
}

