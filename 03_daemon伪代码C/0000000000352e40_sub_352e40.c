// sub_352e40 at 0x352e40, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_352e40()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_353010:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = w2; stack_18[1] = w3;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            w2 = stack_18[0]; w3 = stack_18[1];
            continue;
        }
    }
label_352ecc:
    w1 = *(void*)(x4 + x1);
    x1 ^= 1;
label_352f0c:
    stack_1e = w1;
    stack_20 = x5;
    x2 ^= x1;
    stack_1f = w2;
    if (((w2 >> 0) & 1) != 0) {
label_352f30:
        stack_58 = x0;
        x27 = *(void*)(x0);
        sub_30b8d0();
        x0 = stack_58;
        x1 = *(void*)(x0 + 0x78);
        x2 = stack_20;
        x1 = x2 + x1;
        *(void*)(x0 + 0x78) = x1;
        w1 = stack_1f;
        if (((w1 >> 0) & 1) != 0) {
            w1 = stack_1e;
            if (((w1 >> 0) & 1) == 0) {
                x2 = *(void*)(x0 + 0x80);
                x2 -= 1;
                *(void*)(x0 + 0x80) = x2;
            } else {
                x2 = *(void*)(x0 + 0x80);
                x2 += 1;
                *(void*)(x0 + 0x80) = x2;
            }
        }
        x2 = *(void*)(x0 + 0x78);
        if (((x2 >> 63) & 1) != 0) {
            sub_334430("", 9);
            x0 = stack_58;
        }
        x2 = *(void*)(x0 + 0x80);
        if (((x2 >> 63) & 1) != 0) {
            sub_334430("", 11);
            x0 = stack_58;
        }
        x0 = sub_3531d0();
        stack_28 = x0;
        sub_30bda0(stack_58);
        x0 = stack_28;
        if (x0 != 0) {
            x1 = &sub_353030;
            stack_38[0] = x0; stack_38[1] = xzr;
            x0 = sp + 0x30;
            sub_3699f0(x0, x1);
        }
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        if (x5 != 0) {
            goto label_352f30;
        } else {
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    }
    stack_50 = x30;
    stack_8 = x29;
    if (w2 != 4) {
        if (w2 == 6) {
label_352e94:
            x4 += 0xf00;
            x5 = 1;
            x2 = xzr;
        } else {
            if (w2 != 11) {
                x4 += 0xf00;
                x5 = xzr;
                x2 = 1;
            } else {
                goto label_352e94;
            }
        }
    } else {
        w2 = *(void*)(x1 + 0xb0);
        if (x2 >= 0x2f /* unsigned */) {
label_353004:
            sub_36bea0(0x2f);
            goto label_353010;
        } else {
            x4 += 0xf00;
            w2 = *(void*)(x4 + x2);
            x2 ^= 1;
            x5 = xzr;
        }
    }
    if (w3 != 4) {
        if (w3 == 6) {
label_352ee8:
            x3 = *(void*)(x0 + 0x68);
            if (x1 == x3) {
                x1 = 1;
                *(void*)(x0 + 0x71) = w1;
            }
            x5 -= 1;
            x1 = xzr;
        } else {
            if (w3 != 11) {
                x1 = 1;
            } else {
                goto label_352ee8;
            }
        }
    } else {
        w1 = *(void*)(x1 + 0xb0);
        if (x1 >= 0x2f /* unsigned */) {
            sub_36bea0(0x2f);
            goto label_353004;
        } else {
            goto label_352ecc;
        }
    }
    goto label_352f0c;
}

