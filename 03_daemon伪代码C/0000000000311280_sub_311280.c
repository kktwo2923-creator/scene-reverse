// sub_311280 at 0x311280, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_311280()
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
    stack_30 = x30;
    stack_8 = x29;
    x27 += 0xfd0;
    x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
    stack_10 = x2;
    stack_20 = x1;
    x0 = xzr;
    while (true) {
        if (x0 < x2) {
            stack_18 = x0;
            x26 += 0x3a8;
            (*0x6883a8)(*(void*)(x1 + (x0 << 3)), *(uint64_t*)0x6883a8);
            x1 = stack_18;
            x0 = x1 + 1;
            x1 = stack_20;
            x2 = stack_10;
            continue;
        } else {
            break;
        }
        break;
    }
    x27 += 0xfe8;
    x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
    stack_10 = x2;
    stack_20 = x1;
    x0 = xzr;
    while (true) {
        if (x0 < x2) {
            stack_18 = x0;
            x26 += 0x3a8;
            (*0x6883a8)(*(void*)(x1 + (x0 << 3)), *(uint64_t*)0x6883a8);
            x1 = stack_18;
            x0 = x1 + 1;
            x1 = stack_20;
            x2 = stack_10;
            continue;
        } else {
            break;
        }
        break;
    }
    x0 = 1;
    *(uint64_t*)0x6e65b3 = w0;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

