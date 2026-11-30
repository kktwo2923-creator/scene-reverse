// sub_326050 at 0x326050, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_326050()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_32614c:
            sub_369b70(x0, x1, x2, x30);
            continue;
        }
    }
label_326088:
    *(uint64_t*)0x6bc8a8 = xzr;
    x1 = *(uint64_t*)0x6bc948;
    if (x1 != 0) {
        while (true) {
            if (x1 != 0) {
                x2 += 0x938;
                *(void*)(x1 + 16) = x2;
                x1 = *(void*)(x1);
                continue;
            } else {
                break;
            }
            break;
        }
        x1 = *(uint64_t*)0x6bc938;
        if (x1 == 0) {
            x27 += 0x948;
            x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
            x27 += 0x938;
            *(void*)(x27)[0] = x1; *(void*)(x27)[1] = x2;
        } else {
            x2 = *(uint64_t*)0x6bc950;
            *(void*)(x2) = x1;
            x1 = *(uint64_t*)0x6bc938;
            x2 = *(uint64_t*)0x6bc950;
            *(void*)(x1 + 8) = x2;
            x1 = *(uint64_t*)0x6bc948;
            *(uint64_t*)0x6bc938 = x1;
        }
        x27 += 0x948;
        *(void*)(x27)[0] = xzr; *(void*)(x27)[1] = xzr;
    }
    x0 += 0x930;
    sub_30bda0();
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    x0 += 0x930;
    sub_30b8d0();
    x1 = *(uint64_t*)0x6bc820;
    if (x1 != 0) {
        sub_365130("", 0x28);
        goto label_32614c;
    }
    goto label_326088;
}

