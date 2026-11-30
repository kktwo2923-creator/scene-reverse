// sub_352820 at 0x352820, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_352820()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_3528c8:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, w2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        }
    }
label_35286c:
    x0 = x1 + x2;
    x0 = sub_3513d0(x0);
    x1 = x0;
    x0 = stack_10;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    if (x0 == 0) {
        x0 += 0xe00;
        x1 = 1;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x3 = *(void*)(x1 + 0x20)[0]; x4 = *(void*)(x1 + 0x20)[1];
        w5 = *(void*)(x0 + 0x20);
        x2 = x5 + x2;
        if (x2 >= x4 /* unsigned */) {
label_3528c0:
            sub_36bea0();
            goto label_3528c8;
        } else {
            w2 = *(void*)(x3 + (x2 << 2));
            wzr = w2 + 1;
            if (wzr == 0) {
                x0 += 0xe00;
                x1 = 1;
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                x1 = *(void*)(x1 + 0x38)[0]; x3 = *(void*)(x1 + 0x38)[1];
                if (x2 >= x3 /* unsigned */) {
                    sub_36bea0();
                    goto label_3528c0;
                } else {
                    goto label_35286c;
                }
            }
        }
    }
}

