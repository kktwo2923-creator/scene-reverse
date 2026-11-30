// sub_3115d0 at 0x3115d0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3115d0()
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
    x0 += 0x688;
    *(uint64_t*)0x6be688 = wzr;
    sub_311280();
    sub_319630();
    x0 = *(void*)(x28 + 0x30);
    x0 = *(void*)(x0 + 0xd0);
    x26 = stack_38;
    x27 = *(void*)(x0);
    x2 = 0x1258;
    x0 += x2;
    (*x1)(x0, *(void*)(x26));
    sub_31c960(stack_20, xzr);
    x0 = *(void*)(x28 + 0x30);
    sub_330ac0(*(void*)(x0 + 0xd0));
    sub_3258a0(stack_20);
    sub_311360();
    x0 = 1;
    x1 += 0x688;
    *(uint64_t*)0x6be688 = w0;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

