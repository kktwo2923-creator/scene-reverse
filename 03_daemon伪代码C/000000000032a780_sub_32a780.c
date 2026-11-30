// sub_32a780 at 0x32a780, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_32a780()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_32a848:
            sub_369b70(x0, x1, x2, x30);
            continue;
        }
    }
label_32a7a4:
    x2 = *(void*)(x1 + 8);
    *(uint64_t*)0x6e5cc8 = x2;
    x0 = x1;
    x2 = 0x400;
    while (true) {
        *(void*)(x1)[0] = xzr; *(void*)(x1)[1] = xzr;
        *(void*)(x1)[0] = xzr; *(void*)(x1)[1] = xzr;
        *(void*)(x1)[0] = xzr; *(void*)(x1)[1] = xzr;
        *(void*)(x1)[0] = xzr; *(void*)(x1)[1] = xzr;
        x2 -= 1;
        if (x2 == 0) break;
    }
    *(void*)(x0)[0] = xzr; *(void*)(x0)[1] = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_40 = x30;
    stack_8 = x29;
    x1 = *(uint64_t*)0x6e5cc8;
    if (x1 == 0) {
        x0 += 0xcc0;
        sub_30bda0();
        x1 += 0xba0;
        x0 = sub_312ca0(0x10000, x1, "", 7);
        if (x0 == 0) {
            sub_365130("", 0x1f);
            goto label_32a848;
        } else {
            stack_30 = x0;
            x0 += 0xcc0;
            sub_30b8d0();
            x0 = stack_30;
        }
    } else {
        goto label_32a7a4;
    }
    *(void*)(x0)[0] = xzr; *(void*)(x0)[1] = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

