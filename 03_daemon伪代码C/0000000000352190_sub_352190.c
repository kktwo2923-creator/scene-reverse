// sub_352190 at 0x352190, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_352190()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_20 = x30;
    stack_8 = x29;
    w2 = *(void*)(x0);
    wzr = w2 + 1;
    if (wzr == 0) {
        x0 = *(void*)(x0 + 8);
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x3 = x0;
        x1 += 0xe0;
        while (true) {
            if (x1 == 0) {
                goto label_3521fc;
            } else {
                x4 = *(void*)(x1 + 0x68)[0]; x5 = *(void*)(x1 + 0x68)[1];
                if (x5 == 0) {
label_3521d4:
                    x1 = *(void*)(x1 + 0x248);
                    continue;
                } else {
                    if (x4 > x0 /* unsigned */) {
                        goto label_3521d4;
                    } else {
                        x4 += x5;
                        if (x0 >= x4 /* unsigned */) {
                            goto label_3521d4;
                        } else {
                            goto label_3521f8;
                        }
                        break;
                    }
                    break;
                }
                break;
            }
            break;
        }
label_352200:
        x3 = *(void*)(x3 + 4);
        x4 = 0x7cd0b7fd;
        w3 *= w4;
        x2 ^= x3;
        sub_351f50(x1, x2);
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
label_3521f8:
    goto label_352200;
label_3521fc:
    x1 = xzr;
    goto label_352200;
}

