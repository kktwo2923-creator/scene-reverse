// sub_355a10 at 0x355a10, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_355a10()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_355b50:
            sub_369af0(x0, x1, x2, x30);
            continue;
        }
    }
label_355ab8:
    x0 += 0xbc0;
    sub_30bda0();
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_40 = x30;
    stack_8 = x29;
    x1 = *(void*)(x26 + 8);
    x1 &= 1;
    stack_28 = x1;
    x2 += 0xbd8;
    x1 = x2 + (x1 << 4);
    stack_30 = x1;
    w1 = *(void*)(x26 + 16);
    x0 += 0xbc0;
    sub_30b8d0(x0, w1);
    x1 = stack_30;
    x1 = *(void*)(x1);
    if (x1 != 0) {
label_355b3c:
        sub_365130("", 0x36);
        goto label_355b50;
    }
    w0 = stack_27;
    if (((w0 >> 0) & 1) != 0) {
        x3 = 1;
        x4 = stack_28;
        x3 -= x4;
        x4 += 0xbd8;
        x3 = x4 + (x3 << 4);
        x3 = *(void*)(x3);
        if (x3 != 0) {
label_355b2c:
            sub_365130("", 0x36);
            goto label_355b3c;
        } else {
            x3 = *(uint64_t*)0x6bcbc8;
            if (x3 != 0) {
label_355b1c:
                sub_365130("", 0x1d);
                goto label_355b2c;
            } else {
                x3 += 0x3a8;
                x3 = *(uint64_t*)0x6bd3a8;
                if (x3 == 0) {
                    while (true) {
                        x0 = *(uint64_t*)0x6bcbd0;
                        if (x0 != 0) {
                            x3 = *(void*)(x0);
                            x2 += 0xba8;
                            sub_312d30(x0, 0x10000, x2, x3);
                            continue;
                        } else {
                            break;
                        }
                        break;
                    }
                    *(uint64_t*)0x6bcc10 = wzr;
                    x1 += 0x548;
                    *(uint64_t*)0x6bd548 = wzr;
                } else {
                    goto label_355b1c;
                }
            }
        }
    }
    goto label_355ab8;
}

