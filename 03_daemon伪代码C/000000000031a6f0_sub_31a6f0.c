// sub_31a6f0 at 0x31a6f0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_31a6f0()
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
    stack_10 = x30;
    stack_8 = x29;
    x27 += 0xab8;
    *(void*)(x27)[0] = xzr; *(void*)(x27)[1] = xzr;
    x0 += 0xb90;
    x0 = *(uint64_t*)0x6b8b90;
    if (x0 == 0) {
        x1 = xzr;
        x0 = xzr;
    } else {
        x0 = *(void*)(x0)[0]; x1 = *(void*)(x0)[1];
    }
    x2 = xzr;
    while (true) {
        if (x1 <= x2) {
            break;
        } else {
            x3 = *(void*)(x0 + (x2 << 3));
            x4 = *(void*)(x3 + 0xd0)[0]; x5 = *(void*)(x3 + 0xd0)[1];
            x4 = x5 - x4;
            x5 = *(uint64_t*)0x6bbab8;
            x6 = 0x3ffff;
            x4 += x6;
            if (x5 < ((uint64_t)x4 >> 18)) {
                __asm("lsr x4, x4, #0x12");
                *(uint64_t*)0x6bbab8 = x4;
            }
            x3 = *(void*)(x3 + 0xe0)[0]; x4 = *(void*)(x3 + 0xe0)[1];
            x3 = x4 - x3;
            x4 = *(uint64_t*)0x6bbac0;
            x3 += x6;
            if (x4 < ((uint64_t)x3 >> 18)) {
                __asm("lsr x3, x3, #0x12");
                *(uint64_t*)0x6bbac0 = x3;
            }
            x2 += 1;
            continue;
        }
        break;
    }
    x27 += 0xfd0;
    x0 = *(void*)(x27)[0]; x1 = *(void*)(x27)[1];
    x27 += 0x20;
    *(void*)(x27)[0] = x1; *(void*)(x27)[1] = x1;
    w2 = *(uint64_t*)0x6e5aa0;
    if (w2 != 0) {
        x0 = sub_36bbd0(x0, x1, *(uint64_t*)0x6d9018);
        *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x2;
    }
    *(uint64_t*)0x6d9018 = x0;
    __asm("lsl x0, x1, #0x4");
    *(uint64_t*)0x6bbac8 = x0;
    w0 = *(uint64_t*)0x6bbae1;
    if (((w0 >> 0) & 1) != 0) {
        sub_31a560();
        x27 += 0xb10;
        *(void*)(x27)[0] = x1; *(void*)(x27)[1] = x2;
        w1 = *(uint64_t*)0x6e5aa0;
        if (w1 != 0) {
            x0 = sub_36bbd0(x0, *(uint64_t*)0x6bbb08);
            *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x1;
        }
        *(uint64_t*)0x6bbb08 = x0;
        *(uint64_t*)0x6bbad8 = x3;
    } else {
        x27 += 0x5f0;
        x0 = *(void*)(x27)[0]; x1 = *(void*)(x27)[1];
        x27 += 0xb10;
        *(void*)(x27)[0] = x1; *(void*)(x27)[1] = x1;
        w2 = *(uint64_t*)0x6e5aa0;
        if (w2 != 0) {
            x0 = sub_36bbd0(x0, x1, *(uint64_t*)0x6bbb08);
            *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x2;
        }
        *(uint64_t*)0x6bbb08 = x0;
        *(uint64_t*)0x6bbad8 = x1;
    }
    x0 = *(uint64_t*)0x6bbb10;
    *(uint64_t*)0x6bbad0 = x0;
    x0 += 0xa98;
    *(uint64_t*)0x6bba98 = wzr;
    x27 += 0xab8;
    x0 = *(void*)(x27)[0]; x1 = *(void*)(x27)[1];
    x0 = x1 + x0;
    x1 = *(uint64_t*)0x6bbac8;
    x0 = x1 + x0;
    x1 = *(uint64_t*)0x6bbad8;
    x0 = x1 + x0;
    x0 += 3;
    x1 += 0xa9c;
    *(uint64_t*)0x6bba9c = w0;
    x0 = 3;
    *(uint64_t*)0x6bbaf0 = w0;
    x0 = *(uint64_t*)0x6bbab8;
    x1 = x0 + 3;
    *(uint64_t*)0x6bbaf4 = w1;
    x1 = *(uint64_t*)0x6bbac0;
    x0 += x1;
    x1 = x0 + 3;
    *(uint64_t*)0x6bbaf8 = w1;
    x1 = *(uint64_t*)0x6bbac8;
    x0 += x1;
    x1 = x0 + 3;
    *(uint64_t*)0x6bbafc = w1;
    x1 = *(uint64_t*)0x6bbad0;
    x0 = x1 + x0;
    x0 += 3;
    *(uint64_t*)0x6bbb00 = w0;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

