// _Tidy @ 140014a9c

/* Library Function - Single Match
    protected: void __cdecl std::basic_stringbuf<char,struct std::char_traits<char>,class
   std::allocator<char> >::_Tidy(void) __ptr64
   
   Library: Visual Studio 2017 Release */

void __thiscall
std::basic_stringbuf<char,std::char_traits<char>,std::allocator<char>_>::_Tidy
          (basic_stringbuf<char,std::char_traits<char>,std::allocator<char>_> *this)

{
  LPVOID pvVar1;
  LPVOID pvVar2;
  longlong lVar3;
  
  if (((byte)this[0x70] & 1) != 0) {
    if (**(longlong **)(this + 0x40) == 0) {
      lVar3 = (longlong)**(int **)(this + 0x50) + **(longlong **)(this + 0x38);
    }
    else {
      lVar3 = (longlong)**(int **)(this + 0x58) + **(longlong **)(this + 0x40);
    }
    pvVar1 = (LPVOID)**(longlong **)(this + 0x18);
    pvVar2 = pvVar1;
    if ((0xfff < (ulonglong)(lVar3 - (longlong)pvVar1)) &&
       (pvVar2 = *(LPVOID *)((longlong)pvVar1 + -8),
       0x1f < (ulonglong)((longlong)pvVar1 + (-8 - (longlong)pvVar2)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar2);
  }
  **(undefined8 **)(this + 0x18) = 0;
  **(undefined8 **)(this + 0x38) = 0;
  **(undefined4 **)(this + 0x50) = 0;
  **(undefined8 **)(this + 0x20) = 0;
  **(undefined8 **)(this + 0x40) = 0;
  **(undefined4 **)(this + 0x58) = 0;
  *(undefined8 *)(this + 0x68) = 0;
  *(uint *)(this + 0x70) = *(uint *)(this + 0x70) & 0xfffffffe;
  return;
}

