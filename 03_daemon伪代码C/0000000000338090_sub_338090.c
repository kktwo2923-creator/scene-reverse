// sub_338090 at 0x338090, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_338090()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_30 = x30;
    stack_8 = x29;
    stack_38 = x0;
    x0 += 0x838;
    sub_30b8d0();
    x27 += 0x5f0;
    x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
    stack_18 = x2;
    stack_20 = x1;
    x0 = xzr;
    while (true) {
        if (x0 < x2) {
            stack_10 = x0;
            x26 = stack_38;
            (*x1)(*(void*)(x1 + (x0 << 3)), *(void*)(x26));
            x1 = stack_10;
            x0 = x1 + 1;
            x1 = stack_20;
            x2 = stack_18;
            continue;
        } else {
            break;
        }
        break;
    }
    x0 += 0x838;
    sub_30bda0();
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

