// sub_355790 at 0x355790, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_355790()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_3558f4:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_3557fc:
    w1 = *(void*)(x0 + 12);
    x1 += 1;
    *(void*)(x0 + 12) = w1;
    w1 = *(void*)(x0 + 9);
    if (((w1 >> 0) & 1) != 0) {
        if (((w1 >> 2) & 1) != 0) {
            x2 = *(void*)(x0 + 0x18);
            if (x2 > 0) {
                x1 &= -5;
                *(void*)(x0 + 9) = w1;
                x1 = *(void*)(x0 + 0x48);
                x27 = *(void*)(x1);
                x1 += 0x24;
                w2 = *(uint64_t*)0x6e55b0;
                if (((w2 >> 0) & 1) == 0) {
                    x2 = -1;
                    while (true) {
                        __asm("ldaxr w3, [x1]");
                        x3 += x2;
                        __asm("stlxr w27, w3, [x1]");
                        if (x27 == 0) break;
                    }
                } else {
                    x2 = -1;
                    __asm("ldaddal w2, w3, [x1]");
                    x3 += x2;
                }
            }
        }
    }
    w1 = *(void*)(x0 + 9);
    if (((w1 >> 0) & 1) != 0) {
label_35589c:
        x2 = xzr;
    } else {
        x2 = *(void*)(x0 + 0x18);
        if (x2 <= 0) {
            goto label_35589c;
        } else {
            w2 = *(void*)(x0 + 10);
            if (((w2 >> 0) & 1) == 0) {
                x2 = 1;
            } else {
                w2 = *(void*)(x0 + 12);
                __asm("cset x2, ne");
            }
        }
    }
    stack_1f = w2;
    x2 = x0 + 8;
    sub_30bda0(x0, w1);
    w0 = stack_1f;
    if (((w0 >> 0) & 1) != 0) {
        sub_354180(stack_20);
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    x2 = *(void*)(x0 + 0x20);
    stack_20 = x2;
    w3 = *(void*)(x2 + 11);
    if (((w3 >> 0) & 1) != 0) {
        x3 = *(void*)(x0 + 0x60);
        x4 = *(void*)(x28 + 0x188);
        if (x4 != x3) {
            sub_334430("", 0x2b);
            x2 = stack_20;
        }
    }
    sub_30b8d0(x2);
    x0 = stack_20;
    w1 = *(void*)(x0 + 10);
    if (((w1 >> 0) & 1) == 0) {
        sub_365130("", 0x15);
        goto label_3558f4;
    }
    goto label_3557fc;
}

