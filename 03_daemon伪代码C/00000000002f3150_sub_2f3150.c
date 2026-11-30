// sub_2f3150 at 0x2f3150, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_2f3150()
{
    __asm("mrs x0, midr_el1");
    stack_8 = x0;
    return x0;
}

