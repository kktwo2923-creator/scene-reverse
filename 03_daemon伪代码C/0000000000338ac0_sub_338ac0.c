// sub_338ac0 at 0x338ac0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_338ac0()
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
    x27 += 0x6d0;
    x3 = *(void*)(x27)[0]; x1 = *(void*)(x27)[1];
    x2 = *(uint64_t*)0x6b96e0;
    *(void*)(x0 + 0x130)[0] = x1; *(void*)(x0 + 0x130)[1] = x2;
    w4 = *(uint64_t*)0x6e5aa0;
    if (w4 != 0) {
        sub_36bbd0(x0, x1, x2, x3, *(void*)(x0 + 0x128));
        *(void*)(x25)[0] = x3; *(void*)(x25)[1] = x4;
    }
    *(void*)(x0 + 0x128) = x3;
    x0 = x3;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

