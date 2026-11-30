// sub_33e710 at 0x33e710, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_33e710()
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
    stack_10 = x30;
    stack_8 = x29;
    x1 += 0x588;
    x1 = *(uint64_t*)0x6bd588;
    if (x1 != 0) {
        sub_3652d0();
    } else {
        x1 += 0x590;
        x1 = *(uint64_t*)0x6bd590;
        if (x1 == 0) {
label_33e754:
            sub_331d40();
        } else {
            if (x1 > x0) {
                goto label_33e754;
            }
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

