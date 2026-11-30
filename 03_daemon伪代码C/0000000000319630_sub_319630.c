// sub_319630 at 0x319630, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_319630()
{
    while (true) {
        x16 = *(void*)(x28 + 0x18);
        if (sp <= x16 /* unsigned */) {
label_31972c:
            sub_36d420(x0, x1, x2, x30);
            continue;
        }
    }
label_3196f8:
    *(uint64_t*)0x6bba90 = xzr;
    x0 += 0x9c8;
    x0 = *(uint64_t*)0x6e69c8;
    *(uint64_t*)0x6bbb40 = x0;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    x0 += 0x98;
    sub_338090();
    x0 += 0xd60;
    sub_30b8d0();
    x27 += 0xfd0;
    x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
    x0 += 0xd60;
    sub_30bda0(x0, x1, x2);
    x1 = stack_18;
    x2 = stack_20;
    x0 = xzr;
    while (true) {
        if (x0 >= x1) {
            break;
        } else {
            x3 = *(void*)(x2 + (x0 << 3));
            x4 = *(uint64_t*)0x6d8f78;
            x27 = *(void*)(x4);
            if (x3 < 0x400000 /* unsigned */) {
                x3 = *(void*)(x4 + (x3 << 3));
                x27 = *(void*)(x3);
                x4 = 0x10400;
                x3 += x4;
                x4 = 16;
                while (true) {
                    *(void*)(x3)[0] = xzr; *(void*)(x3)[1] = xzr;
                    *(void*)(x3)[0] = xzr; *(void*)(x3)[1] = xzr;
                    *(void*)(x3)[0] = xzr; *(void*)(x3)[1] = xzr;
                    *(void*)(x3)[0] = xzr; *(void*)(x3)[1] = xzr;
                    x4 -= 1;
                    if (x4 == 0) break;
                }
                x0 += 1;
                continue;
            } else {
                goto label_3196f4;
            }
        }
        break;
    }
    goto label_3196f8;
    sub_36bea0(0x400000);
    goto label_31972c;
}

