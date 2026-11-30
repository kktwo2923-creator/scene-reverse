// sub_303c40 at 0x303c40, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_303c40()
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
    stack_20 = x30;
    stack_8 = x29;
    w0 = *(uint64_t*)0x6e6500;
    if (((w0 >> 0) & 1) == 0) {
        x0 = xzr;
        while (true) {
            if (x0 < 4) {
                x0 = sub_347150(x0);
                x1 = stack_10;
                x2 += 0xbe0;
                *(void*)(x2 + (x1 << 3)) = x0;
                x0 = x1 + 1;
                continue;
            } else {
                break;
            }
            break;
        }
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x0 = 1;
        *(uint64_t*)0x6e55ac = w0;
        x0 = xzr;
        while (true) {
            if (x0 < 16) {
                x0 = sub_347150(x0);
                x1 = stack_8;
                x2 += 0xfa0;
                *(void*)(x2 + (x1 << 3)) = x0;
                x0 = x1 + 1;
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
}

