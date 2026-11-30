// sub_319170 at 0x319170, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_319170()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_319350:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_3192a4:
    x27 += 0x6d0;
    x2 = *(void*)(x27)[0]; x3 = *(void*)(x27)[1];
    x0 = xzr;
    while (true) {
        if (x0 >= x3) {
            break;
        } else {
            x4 = *(void*)(x2 + (x0 << 3));
            x4 = *(void*)(x4 + 0x38);
            if (x4 != 0) {
                *(void*)(x4 + 16) = xzr;
            }
            x0 += 1;
            continue;
        }
        break;
    }
    x0 += 0x960;
    sub_3209b0(x0, *(uint64_t*)0x6bca90);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_50 = x30;
    stack_8 = x29;
    w2 = *(uint64_t*)0x6e6600;
    if (w2 != 2) {
label_31933c:
        sub_365130("", 0x38);
        goto label_319350;
    }
    *(uint64_t*)0x6bcaa8 = x0;
    x2 += 0xa98;
    w2 = *(uint64_t*)0x6bca98;
    x3 += 0xa9c;
    w3 = *(uint64_t*)0x6bca9c;
    x4 = *(uint64_t*)0x6bc820;
    if (x4 != 0) {
label_319328:
        x0 += 0x60;
        x1 += 0x480;
        sub_364d90();
        goto label_31933c;
    }
    if (w3 > w2 /* unsigned */) {
        goto label_319328;
    }
    x2 = *(uint64_t*)0x6e70bc;
    if (w2 > 0) {
        sub_31a960();
    }
    x27 += 0xb10;
    *(void*)(x27)[0] = xzr; *(void*)(x27)[1] = xzr;
    w2 = *(uint64_t*)0x6e6aa0;
    if (w2 != 0) {
        sub_36bbc0(x0, x1, *(uint64_t*)0x6bcb08);
        *(void*)(x25) = x2;
    }
    *(uint64_t*)0x6bcb08 = xzr;
    x27 += 0x6d0;
    x2 = *(void*)(x27)[0]; x3 = *(void*)(x27)[1];
    stack_28 = x3;
    stack_40 = x2;
    x0 = xzr;
    while (true) {
        if (x0 >= x3) {
            break;
        } else {
            stack_20 = x0;
            x1 = *(uint64_t*)0x6e70bc;
            x4 = *(void*)(x2 + (x0 << 3));
            stack_30 = x4;
            if (w1 <= 0) {
                x27 = *(void*)(x4);
                x1 = 0x2550;
                sub_330a50(x4 + x1);
            } else {
                sub_330ac0(x4);
            }
            x1 = stack_30;
            x27 = *(void*)(x1);
            x2 = 0x1258;
            x0 = x1 + x2;
            x0 = sub_325ba0(x0);
            if (((w0 >> 0) & 1) != 0) {
                sub_3258a0(stack_38);
                x1 = stack_20;
                x0 = x1 + 1;
                x2 = stack_40;
                x3 = stack_28;
                continue;
            } else {
                goto label_3192a0;
            }
        }
        break;
    }
    goto label_3192a4;
    sub_336a30();
    x0 = stack_30;
    x1 = *(void*)(x0 + 0x1260);
    if (x1 != 0) {
        x27 = *(void*)(x1);
    }
    x2 = *(void*)(x0 + 0x1268);
    if (x2 != 0) {
        x27 = *(void*)(x2);
    }
    sub_365130("", 0x2f);
    goto label_319328;
}

