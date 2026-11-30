// sub_338140 at 0x338140, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_338140()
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
    x1 += 0x840;
    x1 = *(uint64_t*)0x6e6840;
    stack_18 = x1;
    x2 += 0xb48;
    x2 = *(uint64_t*)0x6b9b48;
    stack_20 = x2;
    x3 = xzr;
    while (true) {
        if (x1 > x3 /* unsigned */) {
            stack_10 = x3;
            x2 = *(void*)(x2 + (x3 << 3));
            x26 = x0;
            (*x1)(x2, *(void*)(x0));
            x1 = stack_10;
            x3 = x1 + 1;
            x0 = stack_38;
            x1 = stack_18;
            x2 = stack_20;
            continue;
        } else {
            break;
        }
        break;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

