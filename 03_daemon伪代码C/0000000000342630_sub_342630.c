// sub_342630 at 0x342630, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_342630()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_342704:
            sub_369af0(x0, x1, x2, x30);
            continue;
        }
    }
label_3426a8:
    *(void*)(x1 + 0xdc8) = xzr;
    x1 += 0x40;
    x0 += 0xd60;
    sub_30b8d0(x0, x1);
    x1 += 0xd68;
    sub_32ce60(stack_20);
    x0 += 0xd60;
    sub_30bda0();
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    x1 = *(void*)(x26 + 8);
    x0 = xzr;
    while (true) {
        x2 = *(void*)(x1 + 0xdc8);
        if (x0 >= x2) {
            break;
        } else {
            if (x0 < 0x80 /* unsigned */) {
                x2 = x1 + 0xdd0;
                x2 = *(void*)(x2 + (x0 << 3));
                x3 = *(uint64_t*)0x6e2870;
                x4 = *(uint64_t*)0x6e2840;
                x3 -= x4;
                *(uint64_t*)0x6e2870 = x3;
                x3 = *(uint64_t*)0x6e2858;
                *(void*)(x2) = x3;
                *(uint64_t*)0x6e1858 = x2;
                x0 += 1;
                continue;
            } else {
                goto label_3426a4;
            }
        }
        break;
    }
    goto label_3426a8;
    sub_36bea0(x0, 0x80);
    goto label_342704;
}

