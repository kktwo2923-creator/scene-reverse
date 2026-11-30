// sub_341d44 at 0x341d44, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_341d44()
{
    if (sp <= x16 /* unsigned */) {
        sub_369b70(x0, x1, x2, x30);
        return sub_341d40(); /* tail call */
    } else {
        stack_10 = x30;
        stack_8 = x29;
        sub_341d40();
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

