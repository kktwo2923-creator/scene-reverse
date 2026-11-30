// sub_319740 at 0x319740, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_319740()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            continue;
        } else {
            break;
        }
        break;
    }
    stack_40 = x30;
    stack_8 = x29;
    x26 = *(uint64_t*)0x6b8b08;
    if (x26 != 0) {
        (*x0)(*(void*)(x26));
    }
    x27 += 0x5d0;
    x2 = *(void*)(x27)[0]; x3 = *(void*)(x27)[1];
    stack_20 = x3;
    stack_30 = x2;
    x0 = xzr;
    while (true) {
        if (x0 >= x3) {
            break;
        } else {
            x4 = *(void*)(x2 + (x0 << 3));
            w5 = *(uint64_t*)0x6e5aa0;
            if (((w5 >> 0) & 1) != 0) {
                stack_18 = x0;
                stack_28 = x4;
                sub_362490(x4, xzr);
                x0 = stack_18;
                x2 = stack_30;
                x3 = stack_20;
                x4 = stack_28;
            }
            *(void*)(x4) = xzr;
            x0 += 1;
            continue;
        }
        break;
    }
    x0 += 0x660;
    sub_30b8d0();
    x1 = *(uint64_t*)0x6bd668;
    while (true) {
        if (x1 == 0) {
            break;
        } else {
            x2 = *(void*)(x1 + 8);
            w3 = *(uint64_t*)0x6e5aa0;
            if (w3 != 0) {
                sub_36bbc0(x0, x1, x2, *(void*)(x1 + 8));
                *(void*)(x25) = x3;
            }
            *(void*)(x1 + 8) = xzr;
            x1 = x2;
            continue;
        }
        break;
    }
    w1 = *(uint64_t*)0x6e5aa0;
    if (w1 != 0) {
        sub_36bbc0(x0, *(uint64_t*)0x6bd668);
        *(void*)(x25) = x1;
    }
    *(uint64_t*)0x6bd668 = xzr;
    x0 += 0x660;
    sub_30bda0();
    x0 += 0x670;
    sub_30b8d0();
    x1 = *(uint64_t*)0x6bd678;
    while (true) {
        if (x1 == 0) {
            break;
        } else {
            x2 = *(void*)(x1 + 0x20);
            w3 = *(uint64_t*)0x6e5aa0;
            if (w3 != 0) {
                sub_36bbc0(x0, x1, x2, *(void*)(x1 + 0x20));
                *(void*)(x25) = x3;
            }
            *(void*)(x1 + 0x20) = xzr;
            x1 = x2;
            continue;
        }
        break;
    }
    w1 = *(uint64_t*)0x6e5aa0;
    if (w1 != 0) {
        sub_36bbc0(x0, *(uint64_t*)0x6bd678);
        *(void*)(x25) = x1;
    }
    *(uint64_t*)0x6bd678 = xzr;
    x0 += 0x670;
    sub_30bda0();
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

