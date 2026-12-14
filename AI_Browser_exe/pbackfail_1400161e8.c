// pbackfail @ 1400161e8

/* Library Function - Single Match
    protected: virtual int __cdecl std::basic_stringbuf<char,struct std::char_traits<char>,class
   std::allocator<char> >::pbackfail(int) __ptr64
   
   Libraries: Visual Studio 2017 Release, Visual Studio 2019 Release */

int __thiscall
std::basic_stringbuf<char,std::char_traits<char>,std::allocator<char>_>::pbackfail
          (basic_stringbuf<char,std::char_traits<char>,std::allocator<char>_> *this,int param_1)

{
  ulonglong uVar1;
  int iVar2;
  
  iVar2 = 0;
  uVar1 = **(ulonglong **)(this + 0x38);
  if (((uVar1 != 0) && (**(ulonglong **)(this + 0x18) < uVar1)) &&
     ((param_1 == -1 || (((char)param_1 == *(char *)(uVar1 - 1) || (((byte)this[0x70] & 2) == 0)))))
     ) {
    **(int **)(this + 0x50) = **(int **)(this + 0x50) + 1;
    **(longlong **)(this + 0x38) = **(longlong **)(this + 0x38) + -1;
    if (param_1 != -1) {
      *(char *)**(undefined8 **)(this + 0x38) = (char)param_1;
      iVar2 = param_1;
    }
    return iVar2;
  }
  return -1;
}

