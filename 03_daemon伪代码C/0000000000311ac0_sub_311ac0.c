// sub_311ac0 at 0x311ac0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_311ac0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369af0(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_40 = x30;
    stack_8 = x29;
    x5 = *(void*)(x26 + 8)[0]; x1 = *(void*)(x26 + 8)[1];
    w6 = *(void*)(x5 + 16);
    if (w6 == 2) {
        sub_31b400(x5, x1, x0);
    } else {
        if (w6 == 7) {
            x5 += 0x18;
            x2 += 0x341;
            sub_31d1f0(x5, 0x18, x2, x0, xzr);
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

